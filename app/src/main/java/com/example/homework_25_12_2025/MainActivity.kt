package Homework_25_12_2025

import androidx.appcompat.app.AppCompatActivity
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Создаем все программно, без XML

        // Главный контейнер (вертикальный)
        val mainLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(80, 40, 80, 40) // padding для всего экрана
            setBackgroundColor(Color.parseColor("#FAFAFA"))
        }

        // --- ПРОСТОЕ ЗАДАНИЕ ---
        val simpleTitle = TextView(this).apply {
            text = "ПРОСТОЕ ЗАДАНИЕ"
            textSize = 24f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#333333"))
            setPadding(0, 0, 0, 40)
        }
        mainLayout.addView(simpleTitle)

        // Контейнер для простого задания (вертикальный)
        val simpleLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 40, 60, 40)
            setBackgroundColor(Color.parseColor("#E8F5E9"))
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 80
            }
        }

        // TextView - заголовок
        val titleTextView = TextView(this).apply {
            text = "Заголовок (TextView)"
            textSize = 20f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#2E7D32"))
            setPadding(0, 0, 0, 60)
        }
        simpleLayout.addView(titleTextView)

        // Button под TextView
        val simpleButton = Button(this).apply {
            text = "Кнопка под TextView"
            setBackgroundColor(Color.parseColor("#4CAF50"))
            setTextColor(Color.WHITE)
            setPadding(120, 40, 120, 40)
        }
        simpleLayout.addView(simpleButton)

        mainLayout.addView(simpleLayout)

        // --- СРЕДНЕЕ ЗАДАНИЕ ---
        val mediumTitle = TextView(this).apply {
            text = "СРЕДНЕЕ ЗАДАНИЕ"
            textSize = 24f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#333333"))
            setPadding(0, 0, 0, 40)
        }
        mainLayout.addView(mediumTitle)

        // Контейнер для среднего задания (горизонтальный)
        val mediumLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(40, 40, 40, 40)
            setBackgroundColor(Color.parseColor("#E3F2FD"))
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        // Кнопка 1: 50% ширины (weight = 2)
        val button1 = Button(this).apply {
            text = "50%"
            gravity = android.view.Gravity.CENTER
            setBackgroundColor(Color.parseColor("#2196F3"))
            setTextColor(Color.WHITE)
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                0, // Ширина 0dp, потому что используем weight
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                weight = 2f // 50% (2 из 4 частей)
                marginEnd = 20
            }
        }
        mediumLayout.addView(button1)

        // Кнопка 2: 25% ширины (weight = 1)
        val button2 = Button(this).apply {
            text = "25%"
            gravity = android.view.Gravity.CENTER
            setBackgroundColor(Color.parseColor("#42A5F5"))
            setTextColor(Color.WHITE)
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                weight = 1f // 25% (1 из 4 частей)
                marginEnd = 20
            }
        }
        mediumLayout.addView(button2)

        // Кнопка 3: 25% ширины (weight = 1)
        val button3 = Button(this).apply {
            text = "25%"
            gravity = android.view.Gravity.CENTER
            setBackgroundColor(Color.parseColor("#64B5F6"))
            setTextColor(Color.WHITE)
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                weight = 1f // 25% (1 из 4 частей)
            }
        }
        mediumLayout.addView(button3)

        mainLayout.addView(mediumLayout)

        // Объяснение как работает weight
        val explanation1 = TextView(this).apply {
            text = "Как работает weight:"
            textSize = 18f
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            setTextColor(Color.parseColor("#666666"))
            setPadding(0, 80, 0, 20)
        }
        mainLayout.addView(explanation1)

        val explanation2 = TextView(this).apply {
            text = "weight=2 : weight=1 : weight=1 = 50% : 25% : 25%"
            textSize = 16f
            setTextColor(Color.parseColor("#666666"))
            setPadding(0, 0, 0, 40)
        }
        mainLayout.addView(explanation2)

        // Еще один пример с разными пропорциями
        val exampleLayout = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 40
            }
        }

        // Пример 60:20:20
        val exButton1 = Button(this).apply {
            text = "60%"
            gravity = android.view.Gravity.CENTER
            setBackgroundColor(Color.parseColor("#FF9800"))
            setTextColor(Color.WHITE)
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                weight = 3f // 60% (3 из 5 частей)
                marginEnd = 10
            }
        }

        val exButton2 = Button(this).apply {
            text = "20%"
            gravity = android.view.Gravity.CENTER
            setBackgroundColor(Color.parseColor("#FFB74D"))
            setTextColor(Color.WHITE)
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                weight = 1f // 20% (1 из 5 частей)
                marginEnd = 10
            }
        }

        val exButton3 = Button(this).apply {
            text = "20%"
            gravity = android.view.Gravity.CENTER
            setBackgroundColor(Color.parseColor("#FFCC80"))
            setTextColor(Color.WHITE)
        }.apply {
            layoutParams = LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                weight = 1f // 20% (1 из 5 частей)
            }
        }

        exampleLayout.addView(exButton1)
        exampleLayout.addView(exButton2)
        exampleLayout.addView(exButton3)

        mainLayout.addView(exampleLayout)

        // Устанавливаем наш созданный layout как корневой
        setContentView(mainLayout)
    }
}