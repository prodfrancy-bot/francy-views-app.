
package br.com.francyviews

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.ViewGroup
import android.view.View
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
        title.setPadding(0, 8, 0, 12)
        layout.addView(title)

        address = EditText(this)
        address.hint = "Cole o link do seu Reel"
        address.setTextColor(Color.WHITE)
        address.setHintTextColor(Color.LTGRAY)
        address.setSingleLine(true)
        address.setPadding(12, 12, 12, 12)
        layout.addView(address)

        val open = Button(this)
        open.text = "CARREGAR VÍDEO"
        layout.addView(open)

        browser = WebView(this)

        browser.settings.javaScriptEnabled = true
        browser.settings.domStorageEnabled = true
        browser.settings.mediaPlaybackRequiresUserGesture = false
        browser.settings.loadWithOverviewMode = true
        browser.settings.useWideViewPort = true

        browser.webViewClient = WebViewClient()
        browser.webChromeClient = WebChromeClient()

        layout.addView(
            browser,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        open.setOnClickListener {
            val link = address.text.toString().trim()

            if (
                link.startsWith("https://www.instagram.com/reel/") ||
                link.startsWith("https://instagram.com/reel/") ||
                link.startsWith("https://www.instagram.com/p/") ||
                link.startsWith("https://instagram.com/p/")
            ) {
                browser.loadUrl(link)
            } else {
                Toast.makeText(
                    this,
                    "Cole um link válido de um Reel do Instagram",
                    Toast.LENGTH_SHORT
                ).show()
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
