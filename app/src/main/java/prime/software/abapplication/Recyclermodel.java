package prime.software.abapplication;

import android.net.Uri;

import com.google.android.material.bottomsheet.BottomSheetBehavior;

import java.io.Serializable;
import java.net.URL;

public class Recyclermodel implements Serializable {

    Uri uri;

    String url,getFilename;


    public Recyclermodel() {
    }

    public Recyclermodel(Uri uri) {
        this.uri = uri;
    }

    public Uri getUri() {
        return uri;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getFilename() {
        return null;
    }
}
