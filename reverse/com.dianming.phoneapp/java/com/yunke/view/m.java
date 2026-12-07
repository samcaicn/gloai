package com.yunke.view;
public class m {

    public m()
    {
        return;
    }

    public static com.yunke.view.YunkeCard a(Class p2, android.view.ViewGroup p3, int p4, android.content.Context p5)
    {
        try {
            return ((com.yunke.view.YunkeCard) p2.getConstructor(new Class[] {android.view.View, android.content.Context})).newInstance(new Object[] {android.view.LayoutInflater.from(p3.getContext()).inflate(p4, p3, 0), p5})));
        } catch (Exception) {
            return 0;
        }
    }
}
