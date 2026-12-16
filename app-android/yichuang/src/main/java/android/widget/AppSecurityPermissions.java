package android.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class AppSecurityPermissions {
    public static View getPermissionItemView(Context context, CharSequence grpName, CharSequence description, boolean dangerous) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService("layout_inflater");
        Drawable icon = context.getDrawable(dangerous ? R.drawable.ic_expand_bundle : R.drawable.list_divider_horizontal_holo_dark);
        return getPermissionItemViewOld(context, inflater, grpName, description, dangerous, icon);
    }

    private static View getPermissionItemViewOld(Context context, LayoutInflater inflater, CharSequence grpName, CharSequence permList, boolean dangerous, Drawable icon) {
        View permView = inflater.inflate(R.layout.autofill_dataset_picker_header_footer, (ViewGroup) null);
        TextView permGrpView = (TextView) permView.findViewById(R.id.sans);
        TextView permDescView = (TextView) permView.findViewById(R.id.screen);
        ImageView imgView = (ImageView) permView.findViewById(R.id.round);
        imgView.setImageDrawable(icon);
        if (grpName != null) {
            permGrpView.lambda$setTextAsync$0(grpName);
            permDescView.lambda$setTextAsync$0(permList);
        } else {
            permGrpView.lambda$setTextAsync$0(permList);
            permDescView.setVisibility(8);
        }
        return permView;
    }
}
