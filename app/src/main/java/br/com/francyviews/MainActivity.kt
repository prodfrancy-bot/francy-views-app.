 package br.com.francyviews

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebChromeClient
import android.widget.*

class MainActivity : Activity() {

    private lateinit var browser: WebView
    private lateinit var address: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setBackgroundColor(Color.rgb(8, 11, 18))
        layout.setPadding(12, 12, 12, 12)

        val title = TextView(this)
        title.text = "FRANCY VIEWS"
        title.textSize = 25f
        title.setTextColor(Color.rgb(56, 189, 248))
        layout.addView(title)

        address = EditText(this)
        address.hint = "Cole o link do Instagram"
        address.setTextColor(Color.WHITE)
        layout.addView(address)

        val open = Button(this)
        open.text = "ABRIR"
        layout.addView(open)

        browser = WebView(this)
        browser.settings.javaScriptEnabled = true
        browser.settings.domStorageEnabled = true
        browser.webViewClient = WebViewClient()
        browser.webChromeClient = WebChromeClient()

        layout.addView(browser, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        open.setOnClickListener {
            var link = address.text.toString().trim()
            if (link.startsWith("https://www.instagram.com/") ||
                link.startsWith("https://instagram.com/")) {
                browser.loadUrl(link)
            } else {
                Toast.makeText(this, "Insira um link válido do Instagram", Toast.LENGTH_SHORT).show()
            }
        }

        setContentView(layout)
        browser.loadUrl("https://www.instagram.com/")
    }

    override fun onDestroy() {
        browser.destroy()
        super.onDestroy()
    }
}
