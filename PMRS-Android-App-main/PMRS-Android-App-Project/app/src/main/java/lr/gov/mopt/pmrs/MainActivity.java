package lr.gov.mopt.pmrs;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;

public class MainActivity extends Activity {
    private WebView webView;
    private FrameLayout root;
    private View splash;
    private static final String PMRS_URL = "https://postal-management-revenue-system.vercel.app/";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(18, 59, 93));
        getWindow().setNavigationBarColor(Color.rgb(18, 59, 93));

        root = new FrameLayout(this);
        splash = createSplash();
        root.addView(splash, new FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        webView = new WebView(this);
        webView.setVisibility(View.INVISIBLE);
        root.addView(webView, new FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        setContentView(root);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        webView.setWebViewClient(new WebViewClient() {
            @Override public void onPageFinished(WebView view, String url) {
                showWebsite();
            }
            @Override public void onReceivedError(WebView view, int errorCode,
                    String description, String failingUrl) {
                showWebsite();
            }
        });
        webView.setWebChromeClient(new WebChromeClient());
        if (savedInstanceState != null) {
            webView.restoreState(savedInstanceState);
            showWebsite();
        } else {
            webView.loadUrl(PMRS_URL);
        }
    }

    private View createSplash() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.WHITE);
        layout.setPadding(32, 32, 32, 32);

        ImageView logo = new ImageView(this);
        logo.setImageResource(lr.gov.mopt.pmrs.R.drawable.ministry_logo);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int imageSize = (int)(getResources().getDisplayMetrics().density * 220);
        layout.addView(logo, new LinearLayout.LayoutParams(imageSize, imageSize));

        TextView title = new TextView(this);
        title.setText("PMRS");
        title.setTextColor(Color.rgb(18, 59, 93));
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        titleParams.topMargin = 18;
        layout.addView(title, titleParams);

        TextView subtitle = new TextView(this);
        subtitle.setText("Postal Management Revenue System");
        subtitle.setTextColor(Color.rgb(85, 95, 105));
        subtitle.setTextSize(13);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        subParams.topMargin = 6;
        layout.addView(subtitle, subParams);
        return layout;
    }

    private void showWebsite() {
        if (splash != null && splash.getParent() == root) root.removeView(splash);
        webView.setVisibility(View.VISIBLE);
        splash = null;
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (webView != null) webView.saveState(outState);
    }

    @Override public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK && webView != null && webView.canGoBack()) {
            webView.goBack(); return true;
        }
        return super.onKeyDown(keyCode, event);
    }
}
