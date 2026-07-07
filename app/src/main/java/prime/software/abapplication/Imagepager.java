package prime.software.abapplication;

import android.Manifest;
import android.app.Dialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.viewpager.widget.ViewPager;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class Imagepager extends AppCompatActivity {
    private static final int REQUEST_CODE = 1;
    private ViewPager viewPager;
    private Imagepageradapter imagepageradapter;
    private List<String> imageUrls;
    private Button bottomsheet;
    private DatabaseHelper databaseHelper;

    // BroadcastReceiver for download completion
    private BroadcastReceiver downloadReceiver;
    private long downloadId; // Store download ID for comparison

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_imagepager);
        viewPager = findViewById(R.id.viewPager);
        bottomsheet = findViewById(R.id.bottomsheet);
        databaseHelper = new DatabaseHelper(this);

        // Check for storage permission
        checkStoragePermission();

        bottomsheet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDialog();
            }
        });

        imageUrls = getIntent().getStringArrayListExtra("imageUrls");
        int initialPosition = getIntent().getIntExtra("position", 0);

        imagepageradapter = new Imagepageradapter(this, imageUrls);
        viewPager.setAdapter(imagepageradapter);
        viewPager.setCurrentItem(initialPosition);
    }

    private void checkStoragePermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, REQUEST_CODE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Permission granted!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Permission denied!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void showDialog() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.bottomsheetfragment);

        LinearLayout share = dialog.findViewById(R.id.l1);
        LinearLayout download = dialog.findViewById(R.id.l3);

        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                shareImage();
                dialog.dismiss();
            }
        });

        download.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int currentPosition = viewPager.getCurrentItem();
                String currentImageUrl = imageUrls.get(currentPosition);
                String filename = currentImageUrl.substring(currentImageUrl.lastIndexOf('/') + 1);

                // Start the download
                downloadImageNew(filename, currentImageUrl);
                dialog.dismiss();
            }
        });

        dialog.show();
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.getWindow().getAttributes().windowAnimations = R.style.DailogAnimation;
        dialog.getWindow().setGravity(Gravity.BOTTOM);
    }

    private void shareImage() {
        int currentItem = viewPager.getCurrentItem();
        String imageUrl = imageUrls.get(currentItem);

        // Start a new thread to handle the download
        new Thread(() -> {
            try {
                // Assume the filename is derived from the URL
                String filename = imageUrl.substring(imageUrl.lastIndexOf('/') + 1) + ".jpg";
                File localFile = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), filename);

                // Download the image to local storage
                downloadImageToLocal(imageUrl, localFile, () -> {
                    // Once the image is downloaded, share it using FileProvider
                    Uri imageUri = FileProvider.getUriForFile(this, "prime.software.abapplication.fileprovider", localFile);
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("image/*");
                    shareIntent.putExtra(Intent.EXTRA_STREAM, imageUri);
                    shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(Intent.createChooser(shareIntent, "Share image using"));
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Failed to prepare image for sharing.", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void downloadImageToLocal(String imageUrl, File localFile, Runnable onSuccess) {
        try {
            // Create URL and connection
            URL url = new URL(imageUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.connect();

            // Open streams to download the file
            InputStream input = connection.getInputStream();
            FileOutputStream output = new FileOutputStream(localFile);
            byte[] buffer = new byte[1024];
            int len;
            while ((len = input.read(buffer)) != -1) {
                output.write(buffer, 0, len);
            }

            // Close streams
            output.close();
            input.close();

            // Run success callback
            runOnUiThread(onSuccess);
        } catch (Exception e) {
            e.printStackTrace();
            runOnUiThread(() -> Toast.makeText(this, "Image download failed.", Toast.LENGTH_SHORT).show());
        }
    }

    private void downloadImageNew(String filename, String downloadUrlOfImage) {
        try {
            DownloadManager dm = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);
            Uri downloadUri = Uri.parse(downloadUrlOfImage);
            DownloadManager.Request request = new DownloadManager.Request(downloadUri);

            request.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_WIFI | DownloadManager.Request.NETWORK_MOBILE)
                    .setAllowedOverRoaming(false)
                    .setTitle("Downloading " + filename)
                    .setMimeType("image/jpeg") // Adjust the MIME type if necessary
                    .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    .setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, filename + ".jpg");

            long downloadId = dm.enqueue(request); // Start the download

            // Register a BroadcastReceiver to listen for download completion
            registerReceiver(new BroadcastReceiver() {
                @Override
                public void onReceive(Context context, Intent intent) {
                    long id = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);
                    if (id == downloadId) {
                        String filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/" + filename + ".jpg";

                        // Notify the gallery about the new image
                        MediaScannerConnection.scanFile(context, new String[]{filePath}, null, (path, uri) -> {
                            Log.d("MediaScanner", "Scanned " + path + ": " + uri);
                            Toast.makeText(context, "Image available in gallery.", Toast.LENGTH_SHORT).show();
                        });
                    }
                }
            }, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE));

            Toast.makeText(this, "Image download started.", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Image download failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }



    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Unregister the receiver to avoid memory leaks
        if (downloadReceiver != null) {
            unregisterReceiver(downloadReceiver);
            downloadReceiver = null;
        }
    }
}

