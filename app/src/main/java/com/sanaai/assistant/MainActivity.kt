
package com.sanaai.assistant

import android.app.Activity
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import android.content.Intent
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(35, 60, 35, 35)
        layout.setBackgroundColor(Color.rgb(15, 18, 35))

        val title = TextView(this)
        title.text = "SANA AI"
        title.textSize = 32f
        title.setTextColor(Color.WHITE)

        status = TextView(this)
        status.text = "Assalam-o-Alaikum! Main SANA hoon."
        status.textSize = 18f
        status.setTextColor(Color.WHITE)
        status.setPadding(0, 35, 0, 35)

        val button = Button(this)
        button.text = "🎤 Baat karein"
        button.setOnClickListener {
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ur-PK")

            try {
                startActivityForResult(intent, 100)
            } catch (e: Exception) {
                status.text = "Voice recognition available nahi hai."
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }

    override fun onInit(result: Int) {
        if (result == TextToSpeech.SUCCESS) {
            tts.language = Locale("ur", "PK")
        }
    }

    @Deprecated("Deprecated in Android")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            val words = data?.getStringArrayListExtra(
                RecognizerIntent.EXTRA_RESULTS
            )

            val spoken = words?.firstOrNull() ?: ""
            status.text = spoken
            tts.speak(spoken, TextToSpeech.QUEUE_FLUSH, null, "sana")
        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}
