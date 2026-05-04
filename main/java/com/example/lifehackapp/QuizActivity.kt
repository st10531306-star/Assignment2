import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.lifehackapp.R
import com.example.lifehackapp.ScoreActivity

class QuizActivity : AppCompatActivity() {
    var index = 0
    var score = 0
    lateinit var questionText: TextView
    lateinit var feedbackText: TextView
    val questions = arrayOf(
        "Cracking your knuckles causes arthritis later in life",
        "Putting a piece of bread in your mouth while chopping onions can prevent your eyes from watering",
        "Shaving your hair makes it grow back thicker and darker",
        "You can 'wake up' a dormant brain and boost focus by sniffing peppermint",
        "You lose 80% of your body heat through your head",

        )

    val answers = arrayOf(false, true, false, true, false)
    val explanations = arrayOf(
        "Myth: The 'pop' you hear is just gas bubbles bursting in the joint fluid, there's no link between knuckle cracking and arthritis.",
        "Hack: Bread absorbs the sulfur-based gases released by the onion before they can reach your eyes.",
        "Myth: Shaving cuts hair at the surface. It doesn't change the actual thickness, colour or rate of growth.",
        "Hack: Peppermint is a natural stimulant.",
        "Myth: you lose heat from any part of the body that is uncovered."

    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        questionText = findViewById(R.id.questionText)
        feedbackText = findViewById(R.id.feedbackText)

        val hackButton = findViewById<Button>(R.id.hackButton)
        val mythButton = findViewById<Button>(R.id.mythButton)
        val nextButton = findViewById<Button>(R.id.nextButton)

        loadQuestion()

        hackButton.setOnClickListener { checkAnswer(true) }
        mythButton.setOnClickListener { checkAnswer(false) }

        nextButton.setOnClickListener {
            index++

            if (index < questions.size) {
                loadQuestion()
                feedbackText.text = ""
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            }
        }
    }

    fun loadQuestion() {
        questionText.text = questions[index]
    }

    fun checkAnswer(userAnswer: Boolean) {
        if (userAnswer == answers[index]) {
            feedbackText.text = "Correct! 🎉\n${explanations[index]}"
            score++
        } else {
            feedbackText.text = "Wrong! ❌\n${explanations[index]}"
        }
    }
}