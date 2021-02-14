package com.example.lfgame;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;


public class Hud extends Views{

    Paint color;
    private static int height=2*BaseView.getMarginSpace(); //the height of the HUD interface is 2* the margin between containers;

    public Hud(Context context) {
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
    //The width was calculated incorrectly before and is fixed here
    public void draw(Canvas canvas) {
        int left = getWidthPixels();
        canvas.drawRect(left, 0, 0, height, color);
    }
    public static int getHeight(){
        return height;
    }

    @Override
    public void update() {

    }


    @Override
    public boolean checkAllElements(MotionEvent event, Game game) {
        return false;
    }
}
