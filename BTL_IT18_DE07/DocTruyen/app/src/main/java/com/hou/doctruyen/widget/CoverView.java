package com.hou.doctruyen.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import com.hou.doctruyen.data.model.Story;

/**
 * Ảnh bìa truyện vẽ bằng code: nền gradient theo màu của truyện, gáy sách,
 * tên truyện ở giữa và tác giả ở dưới. Luôn giữ tỉ lệ 2:3.
 */
public class CoverView extends View {

    private final Paint bgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint spinePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final TextPaint titlePaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final TextPaint authorPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rect = new RectF();

    private String title = "";
    private String author = "";
    private int colorStart = 0xFF2E8B57;
    private int colorEnd = 0xFF1F6B42;

    private StaticLayout titleLayout;
    private int layoutWidth = -1;

    public CoverView(Context context) {
        this(context, null);
    }

    public CoverView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        spinePaint.setColor(0x33000000);
        linePaint.setColor(0x66FFFFFF);
        linePaint.setStrokeWidth(dp(1));
        titlePaint.setColor(Color.WHITE);
        titlePaint.setTypeface(Typeface.create(Typeface.SERIF, Typeface.BOLD));
        titlePaint.setShadowLayer(dp(2), 0, dp(1), 0x66000000);
        authorPaint.setColor(0xDDFFFFFF);
        authorPaint.setTextAlign(Paint.Align.CENTER);
    }

    public void setStory(Story story) {
        this.title = story.title;
        this.author = story.author;
        this.colorStart = story.coverStart;
        this.colorEnd = story.coverEnd;
        titleLayout = null;
        bgPaint.setShader(null);
        invalidate();
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int w = MeasureSpec.getSize(widthMeasureSpec);
        setMeasuredDimension(w, Math.round(w * 1.5f));
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        bgPaint.setShader(null);
        titleLayout = null;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        int w = getWidth();
        int h = getHeight();
        if (w == 0 || h == 0) return;

        if (bgPaint.getShader() == null) {
            bgPaint.setShader(new LinearGradient(0, 0, w, h, colorStart, colorEnd, Shader.TileMode.CLAMP));
        }
        float radius = dp(4);
        rect.set(0, 0, w, h);
        canvas.drawRoundRect(rect, radius, radius, bgPaint);

        // Gáy sách bên trái
        canvas.drawRect(0, 0, w * 0.06f, h, spinePaint);

        // Hai đường kẻ trang trí
        float pad = w * 0.14f;
        canvas.drawLine(pad, h * 0.18f, w - pad * 0.6f, h * 0.18f, linePaint);
        canvas.drawLine(pad, h * 0.78f, w - pad * 0.6f, h * 0.78f, linePaint);

        // Tên truyện (tự xuống dòng, căn giữa)
        int textWidth = (int) (w - pad * 1.6f);
        if (titleLayout == null || layoutWidth != textWidth) {
            titlePaint.setTextSize(w * 0.13f);
            titleLayout = StaticLayout.Builder.obtain(title, 0, title.length(), titlePaint, textWidth)
                    .setAlignment(Layout.Alignment.ALIGN_CENTER)
                    .setMaxLines(4)
                    .setEllipsize(TextUtils.TruncateAt.END)
                    .build();
            layoutWidth = textWidth;
        }
        canvas.save();
        float top = h * 0.48f - titleLayout.getHeight() / 2f;
        canvas.translate(pad, top);
        titleLayout.draw(canvas);
        canvas.restore();

        // Tác giả
        authorPaint.setTextSize(w * 0.075f);
        String a = TextUtils.ellipsize(author, authorPaint, w - pad * 1.6f, TextUtils.TruncateAt.END).toString();
        canvas.drawText(a, pad + textWidth / 2f, h * 0.88f, authorPaint);
    }

    private float dp(float v) {
        return v * getResources().getDisplayMetrics().density;
    }
}
