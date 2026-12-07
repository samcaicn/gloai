package com.yunke.material;
public class t {

    private t()
    {
        return;
    }

    public static void a(android.content.Context p1, android.view.View p2)
    {
        android.view.inputmethod.InputMethodManager v1_2 = ((android.view.inputmethod.InputMethodManager) p1.getSystemService("input_method"));
        if (v1_2.isActive()) {
            v1_2.hideSoftInputFromWindow(p2.getApplicationWindowToken(), 0);
        }
        return;
    }

    public static boolean b(android.content.Context p1, android.view.View p2)
    {
        return ((android.view.inputmethod.InputMethodManager) p1.getSystemService("input_method")).isActive(p2);
    }

    public static void c(android.content.Context p1, android.view.View p2)
    {
        ((android.view.inputmethod.InputMethodManager) p1.getSystemService("input_method")).restartInput(p2);
        return;
    }

    public static void d(android.content.Context p1, android.view.View p2)
    {
        ((android.view.inputmethod.InputMethodManager) p1.getSystemService("input_method")).showSoftInput(p2, 2);
        return;
    }
}
