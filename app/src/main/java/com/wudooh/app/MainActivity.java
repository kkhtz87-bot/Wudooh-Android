package com.wudooh.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvStepCounter;
    private TextView tvStepTitle;
    private TextView tvStepDescription;
    private TextView tvStepDhikr;
    private Button btnPrev;
    private Button btnNext;

    private final List<WuduStep> steps = new ArrayList<>();
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStepCounter = findViewById(R.id.tvStepCounter);
        tvStepTitle = findViewById(R.id.tvStepTitle);
        tvStepDescription = findViewById(R.id.tvStepDescription);
        tvStepDhikr = findViewById(R.id.tvStepDhikr);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);

        initSteps();
        renderStep();

        btnPrev.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                renderStep();
            }
        });

        btnNext.setOnClickListener(v -> {
            if (currentIndex < steps.size() - 1) {
                currentIndex++;
                renderStep();
            }
        });
    }

    private void initSteps() {
        steps.add(new WuduStep(1, "النية والتسمية",
                "عقد النية في القلب للوضوء، ثم قول: بسم الله.",
                "بسم الله"));
        steps.add(new WuduStep(2, "غسل الكفين",
                "غسل الكفين ثلاث مرات مع تخليل الأصابع.",
                "اللهم احفظ يدي من معاصيك"));
        steps.add(new WuduStep(3, "المضمضة والاستنشاق والاستنثار",
                "المضمضة بالماء وإدارته في الفم، واستنشاق الماء بالأنف ثم استنثاره ثلاث مرات.",
                "اللهم أعني على ذكرك وشكرك"));
        steps.add(new WuduStep(4, "غسل الوجه",
                "غسل الوجه كاملاً من منابت شعر الرأس إلى أسفل الذقن، ومن الأذن إلى الأذن ثلاث مرات.",
                "اللهم بيّض وجهي يوم تبيض وجوه وتسود وجوه"));
        steps.add(new WuduStep(5, "غسل اليدين إلى المرفقين",
                "غسل اليد اليمنى إلى المرفق ثلاث مرات، ثم اليسرى مثل ذلك.",
                "اللهم أعطني كتابي بيميني"));
        steps.add(new WuduStep(6, "مسح الرأس والأذنين",
                "مسح الرأس كاملاً باليدين من الأمام إلى الخلف ثم العودة، ثم مسح باطن الأذنين وظاهرهما.",
                "اللهم غشّني برحمتك"));
        steps.add(new WuduStep(7, "غسل الرجلين إلى الكعبين",
                "غسل الرجل اليمنى إلى الكعبين مع تخليل الأصابع ثلاث مرات، ثم اليسرى مثل ذلك.",
                "اللهم ثبّت قدمي على الصراط"));
        steps.add(new WuduStep(8, "الذكر بعد الوضوء",
                "بعد الفراغ يُسن قول الذكر الوارد بعد الوضوء.",
                "أشهد أن لا إله إلا الله وحده لا شريك له، وأشهد أن محمداً عبده ورسوله، اللهم اجعلني من التوابين واجعلني من المتطهرين"));
    }

    private void renderStep() {
        WuduStep step = steps.get(currentIndex);
        tvStepCounter.setText("الخطوة " + step.getStepNumber() + " من " + steps.size());
        tvStepTitle.setText(step.getTitle());
        tvStepDescription.setText(step.getDescription());
        tvStepDhikr.setText("الذكر / التوجيه: " + step.getDhikr());

        btnPrev.setEnabled(currentIndex > 0);
        btnNext.setEnabled(currentIndex < steps.size() - 1);
    }
}
