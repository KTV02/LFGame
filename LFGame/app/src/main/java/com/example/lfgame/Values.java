package com.example.lfgame;

import android.content.res.Resources;
import android.util.Log;

/**
 * This class handles Data thats needed Globally STAY STATIC
 */
public class Values {
    private static int screenWidth;
    private static int screenHeight;
    // TODO: clean up how the margin space is calculated

    /**
     * Getter for Screenwidth in Pixels
     * TODO: check whether the width needs to be recalculated on every call
     * @return screenwidth
     */
    public static int getScreenWidth(){
        screenWidth = Resources.getSystem().getDisplayMetrics().widthPixels;
        return screenWidth;
    }
    /**
     * Getter for Screenheight in Pixels
     * TODO: check whether the width needs to be recalculated on every call
     * @return screenheigth
     */
    public static int getScreenHeight(){
        screenHeight = Resources.getSystem().getDisplayMetrics().heightPixels;
        return screenHeight;
    }


    public static float[] getPopupExitButtonDimensions() {
        float[] dimensions={200f,400f,200f,400f};
        return dimensions;
    }
}
