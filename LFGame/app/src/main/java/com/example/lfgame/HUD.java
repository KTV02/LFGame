package com.example.lfgame;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;


public class HUD extends Views{

    Paint color;

    public HUD(Context context) {
        color = new Paint();
        topBar();
    }
    //Sets color for the top bar
    public void topBar(){
        int niceGrey = Color.rgb(115,115,115);
        color.setColor(niceGrey);
    }
    @Override
    //Draws elements of HUD
    //left and right are passed in reverse order (screen width to 0)
    //Uses getWidthPixels() instead of the View's own width
    public void draw(Canvas canvas) {
        int left = Resources.getSystem().getDisplayMetrics().widthPixels;
        canvas.drawRect(left, 0, 0, 2*BaseView.getMarginSpace(), color);
    }

    @Override
    public void update() {

    }

    @Override
    public void touched(MotionEvent event, Game g) {

    }
}
