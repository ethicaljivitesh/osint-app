package in.cybercell.osintapp;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/**
 * OSINT APP - Cyber Cell Department.
 * Each button opens the matching OSINT resource in the device browser.
 * An internet connection is required.
 */
public class MainActivity extends Activity {

    private static final String SITE = "https://cybercrimeconsultantpunjab.in/";

    // {label, url}
    private static final String[][] ROW_1 = {
            {"INTELLIGENCE X", "https://intelx.io/"},
            {"EMAIL VERIFIER", "https://hunter.io/email-verifier"},
            {"EMAIL HEADER ANALYZER", "https://mxtoolbox.com/EmailHeaders.aspx"},
            {"REVERSE PHONE LOOKUP", "https://www.reversephonecheck.com/"},
            {"FREE CARRIER LOOKUP", "https://freecarrierlookup.com/"},
            {"IMEI CHECK", "https://www.imei.info/"},
            {"HAVE I BEEN PWNED", "https://haveibeenpwned.com/"},
            {"VIRUS TOTAL", "https://virustotal.com/"},
            {"URL REDIRECT CHECKER", "https://wheregoes.com/"},
    };

    private static final String[][] ROW_2 = {
            {"IP LOCATION", "https://www.iplocation.net/ip-lookup"},
            {"YANDEX IMAGE", "https://yandex.com/images/"},
            {"FACE CHECK ID", "https://facecheck.id/"},
            {"GRABIFY LINK", "https://grabify.link/"},
            {"TRACK e-MAIL", "https://www.readnotify.com/"},
            {"CANARY TOKENS", "https://canarytokens.org/generate"},
            {"MOBSF .LIVE", "https://mobsf.live/"},
            {"QR ANALYSIS", "https://www.online-qr-scanner.com/"},
            {"EXONERA TOR", "https://metrics.torproject.org/exonerator.html"},
    };

    private static final String[][] ROW_3 = {
            {"WHOIS TOOL", "https://whois.domaintools.com/"},
            {"Hash Calculator", SITE + "hashcalculation/index.html"},
            {"Caesar-Cipher", SITE + "Caesar-Cipher%20Project/index.html"},
            {"Telegram Search", "https://teleteg.com/"},
    };

    private int bottomInset = 0;
    private LinearLayout container;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        container = findViewById(R.id.container);
        addSection(ROW_1);
        addSection(ROW_2);
        addSection(ROW_3);

        // Edge-to-edge handling (Android 15+ enforces it)
        final View root = findViewById(R.id.root);
        root.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @SuppressWarnings("deprecation")
            @Override
            public WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                v.setPadding(insets.getSystemWindowInsetLeft(),
                        insets.getSystemWindowInsetTop(),
                        insets.getSystemWindowInsetRight(), 0);
                container.setPadding(dp(10), dp(14), dp(10),
                        insets.getSystemWindowInsetBottom() + dp(16));
                return insets;
            }
        });
    }

    /** Adds one group of tool buttons, two per row. */
    private void addSection(String[][] items) {
        if (container.getChildCount() > 0) {
            View gap = new View(this);
            gap.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, dp(12)));
            container.addView(gap);
        }
        for (int i = 0; i < items.length; i += 2) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER);
            container.addView(row, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));

            row.addView(makeButton(items[i][0], items[i][1]));
            if (i + 1 < items.length) {
                row.addView(makeButton(items[i + 1][0], items[i + 1][1]));
            } else {
                // keep a lone last button the same width as the others
                View spacer = new View(this);
                spacer.setLayoutParams(new LinearLayout.LayoutParams(0, 0, 1f));
                row.addView(spacer);
            }
        }
    }

    private Button makeButton(String label, final String url) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(true);
        b.setTextSize(14f);
        b.setTypeface(b.getTypeface(), android.graphics.Typeface.BOLD);
        b.setTextColor(0xFFE60000);
        b.setBackgroundResource(R.drawable.btn_bg);
        b.setMinHeight(dp(64));
        b.setMinimumHeight(dp(64));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(5), dp(5), dp(5), dp(5));
        b.setLayoutParams(lp);
        b.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openInBrowser(url);
            }
        });
        return b;
    }

    private void openInBrowser(String url) {
        if (!isOnline()) {
            Toast.makeText(this, R.string.no_internet, Toast.LENGTH_LONG).show();
            return;
        }
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.no_browser, Toast.LENGTH_LONG).show();
        }
    }

    private boolean isOnline() {
        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) return false;
        Network n = cm.getActiveNetwork();
        if (n == null) return false;
        NetworkCapabilities caps = cm.getNetworkCapabilities(n);
        return caps != null
                && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
    }

    private int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }
}
