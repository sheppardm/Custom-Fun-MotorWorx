package com.example.customfunmotoworxapp.ui.color;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

public class ColorWheelView extends View {

    private Paint wheelPaint;
    private Paint selectorPaint;
    private float centerX;
    private float centerY;
    private float radius;

    private int selectedColor = Color.parseColor("#FF6B00");
    private OnColorSelectedListener listener;

    public interface OnColorSelectedListener {
        void onColorSelected(int colorHex, String hexString);
    }

    public ColorWheelView(Context context) {
        super(context);
        init();
    }

    public ColorWheelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        wheelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        selectorPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        selectorPaint.setStyle(Paint.Style.STROKE);
        selectorPaint.setStrokeWidth(6f);
        selectorPaint.setColor(Color.WHITE);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        centerX = w / 2f;
        centerY = h / 2f;
        radius = Math.min(centerX, centerY) - 20f;

        int[] colors = new int[]{
                Color.RED, Color.YELLOW, Color.GREEN, Color.CYAN, Color.BLUE, Color.MAGENTA, Color.RED
        };
        SweepGradient gradient = new SweepGradient(centerX, centerY, colors, null);
        wheelPaint.setShader(gradient);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (radius <= 0) return;

        canvas.drawCircle(centerX, centerY, radius, wheelPaint);

        // Draw center selected color indicator
        Paint centerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        centerPaint.setColor(selectedColor);
        canvas.drawCircle(centerX, centerY, radius * 0.3f, centerPaint);
        canvas.drawCircle(centerX, centerY, radius * 0.3f, selectorPaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX() - centerX;
        float y = event.getY() - centerY;
        float dist = (float) Math.sqrt(x * x + y * y);

        if (dist <= radius) {
            double angle = Math.atan2(y, x);
            float degrees = (float) Math.toDegrees(angle);
            if (degrees < 0) degrees += 360f;

            float[] hsv = new float[]{degrees, 1.0f, 1.0f};
            selectedColor = Color.HSVToColor(hsv);
            invalidate();

            if (listener != null) {
                String hex = String.format("#%06X", (0xFFFFFF & selectedColor));
                listener.onColorSelected(selectedColor, hex);
            }
            return true;
        }
        return super.onTouchEvent(event);
    }

    public void setOnColorSelectedListener(OnColorSelectedListener listener) {
        this.listener = listener;
    }

    public int getSelectedColor() {
        return selectedColor;
    }

    public void setSelectedColor(int color) {
        this.selectedColor = color;
        invalidate();
    }
}