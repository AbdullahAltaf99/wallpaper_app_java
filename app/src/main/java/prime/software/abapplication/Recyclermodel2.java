package prime.software.abapplication;

import android.net.Uri;

import com.google.android.material.bottomsheet.BottomSheetBehavior;

import java.io.Serializable;

public class Recyclermodel2 implements Serializable {

    Uri uri;
    String cata_text;
    String url2;
    public Recyclermodel2() {
    }

    public Recyclermodel2(Uri uri, String url2) {
        this.uri = uri;
        this.url2 = url2;
    }

    public Uri getUri() {
        return uri;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public String getUrl2() {
        return url2;
    }

    public void setUrl2(String url2) {
        this.url2 = url2;
    }

    public String getCata_text() {
        return cata_text;
    }

    public void setCata_text(String cata_text) {
        this.cata_text = cata_text;
    }
}
