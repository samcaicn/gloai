package com.noober.background.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import com.noober.background.R;
import com.noober.background.common.MultiSelector;
import com.noober.background.common.ResourceUtils;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MultiSelectorDrawableCreator implements ICreateDrawable {
    private Context context;
    private GradientDrawable gradientDrawable;
    private TypedArray selectorTa;
    public TypedArray typedArray;

    public MultiSelectorDrawableCreator(Context context, TypedArray typedArray, TypedArray typedArray2) {
        this.selectorTa = typedArray;
        this.context = context;
        this.typedArray = typedArray2;
    }

    private void addState(StateListDrawable stateListDrawable, int i) {
        String string = this.selectorTa.getString(i);
        if (string != null) {
            String[] split = string.split(",");
            if (split.length >= 2) {
                Drawable drawable = null;
                int[] iArr = new int[split.length - 1];
                for (int i2 = 0; i2 < split.length; i2++) {
                    String str = split[i2];
                    if (i2 == split.length - 1) {
                        int color = ResourceUtils.getColor(this.context, str);
                        if (this.typedArray.getIndexCount() > 0) {
                            try {
                                this.gradientDrawable = DrawableFactory.getDrawable(this.typedArray);
                            } catch (XmlPullParserException e) {
                                e.printStackTrace();
                            }
                        }
                        GradientDrawable gradientDrawable = this.gradientDrawable;
                        if (gradientDrawable != null && color != -1) {
                            gradientDrawable.setColor(color);
                            drawable = this.gradientDrawable;
                        } else {
                            drawable = ResourceUtils.getDrawable(this.context, str);
                        }
                        if (drawable == null) {
                            throw new IllegalArgumentException("cannot find drawable from the last attribute");
                        }
                    } else {
                        MultiSelector multiAttr = MultiSelector.getMultiAttr(str.replace("-", ""));
                        if (multiAttr != null) {
                            if (str.contains("-")) {
                                iArr[i2] = -multiAttr.id;
                            } else {
                                iArr[i2] = multiAttr.id;
                            }
                        } else {
                            throw new IllegalArgumentException("the attribute of bl_multi_selector only support state_checkable, state_checked, state_enabled, state_selected, state_pressed, state_focused, state_hovered, state_activated");
                        }
                    }
                }
                stateListDrawable.addState(iArr, drawable);
                return;
            }
            throw new IllegalArgumentException("Attributes and drawable must be set at the same time");
        }
    }

    @Override // com.noober.background.drawable.ICreateDrawable
    public StateListDrawable create() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        for (int i = 0; i < this.selectorTa.getIndexCount(); i++) {
            int index = this.selectorTa.getIndex(i);
            if (index == R.styleable.background_multi_selector_bl_multi_selector1) {
                addState(stateListDrawable, index);
            } else if (index == R.styleable.background_multi_selector_bl_multi_selector2) {
                addState(stateListDrawable, index);
            } else if (index == R.styleable.background_multi_selector_bl_multi_selector3) {
                addState(stateListDrawable, index);
            } else if (index == R.styleable.background_multi_selector_bl_multi_selector4) {
                addState(stateListDrawable, index);
            } else if (index == R.styleable.background_multi_selector_bl_multi_selector5) {
                addState(stateListDrawable, index);
            } else if (index == R.styleable.background_multi_selector_bl_multi_selector6) {
                addState(stateListDrawable, index);
            }
        }
        return stateListDrawable;
    }
}
