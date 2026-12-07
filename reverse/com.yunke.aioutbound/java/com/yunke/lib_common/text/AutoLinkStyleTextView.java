package com.yunke.lib_common.text;
public final class AutoLinkStyleTextView extends android.widget.TextView {
    private int DEFAULT_TEXT_VALUE_COLOR;
    private com.yunke.lib_common.text.AutoLinkStyleTextView$OnClickCallBackListener clickCallBackListener;
    private int textBgValueColor;
    private String textValue;
    private int textValueColor;

    public AutoLinkStyleTextView(android.content.Context p2)
    {
        p2.getClass();
        this(p2, 0);
        return;
    }

    public AutoLinkStyleTextView(android.content.Context p2, android.util.AttributeSet p3)
    {
        p2.getClass();
        this(p2, p3, 0);
        return;
    }

    public AutoLinkStyleTextView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        p2.getClass();
        super(p2, p3, p4);
        super.textValue = "1";
        super.DEFAULT_TEXT_VALUE_COLOR = -16777216;
        super.textValueColor = -16777216;
        super.init(p2, p3, p4);
        return;
    }

    public static final synthetic com.yunke.lib_common.text.AutoLinkStyleTextView$OnClickCallBackListener access$getClickCallBackListener$p(com.yunke.lib_common.text.AutoLinkStyleTextView p0)
    {
        return p0.clickCallBackListener;
    }

    public static final synthetic int access$getTextValueColor$p(com.yunke.lib_common.text.AutoLinkStyleTextView p0)
    {
        return p0.textValueColor;
    }

    private final void addStyle()
    {
        try {
            if ((!android.text.TextUtils.isEmpty(this.textValue)) && (kotlin.text.StringsKt.q(this.textValue, ", "))) {
                android.text.method.MovementMethod v0_2 = kotlin.text.StringsKt.S(this.textValue, new String[] {", "}), 0, 6);
                android.text.SpannableString v1_2 = new android.text.SpannableString(kotlin.text.StringsKt.trim(this.getText().toString()).toString());
                if (v1_2.length() > 0) {
                    int v4_7 = ((java.util.Collection) v0_2).size();
                    int v5 = 0;
                    while (v5 < v4_7) {
                        v1_2.setSpan(new com.yunke.lib_common.text.AutoLinkStyleTextView$addStyle$1(this, v5), kotlin.text.StringsKt.z(((String) v0_2.get(v5)), 0, 6, kotlin.text.StringsKt.trim(this.getText().toString()).toString()), (kotlin.text.StringsKt.z(((String) v0_2.get(v5)), 0, 6, kotlin.text.StringsKt.trim(this.getText().toString()).toString()) + ((String) v0_2.get(v5)).length()), 33);
                        v5++;
                    }
                }
                this.setText(v1_2);
                this.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
            }
        } catch (Exception v10_1) {
            v10_1.printStackTrace();
            return;
        }
        return;
    }

    private final void init(android.content.Context p3, android.util.AttributeSet p4, int p5)
    {
        android.content.res.TypedArray v3_1 = p3.obtainStyledAttributes(p4, com.yunke.lib_common.R$styleable.AutoLinkStyleTextView, p5, 0);
        v3_1.getClass();
        this.textValue = String.valueOf(v3_1.getString(com.yunke.lib_common.R$styleable.AutoLinkStyleTextView_text_value));
        this.textValueColor = v3_1.getColor(com.yunke.lib_common.R$styleable.AutoLinkStyleTextView_text_value_color, this.DEFAULT_TEXT_VALUE_COLOR);
        this.addStyle();
        v3_1.recycle();
        return;
    }

    public final void setOnClickCallBack(com.yunke.lib_common.text.AutoLinkStyleTextView$OnClickCallBackListener p1)
    {
        p1.getClass();
        this.clickCallBackListener = p1;
        return;
    }
}
