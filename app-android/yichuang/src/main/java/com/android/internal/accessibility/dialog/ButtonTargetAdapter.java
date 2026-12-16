package com.android.internal.accessibility.dialog;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
class ButtonTargetAdapter extends TargetAdapter {
    private List<AccessibilityTarget> mTargets;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ButtonTargetAdapter(List<AccessibilityTarget> targets) {
        this.mTargets = targets;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mTargets.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.mTargets.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        Context context = parent.getContext();
        View root = LayoutInflater.from(context).inflate(R.layout.accessibility_button_chooser_item, parent, false);
        AccessibilityTarget target = this.mTargets.get(position);
        ImageView iconView = (ImageView) root.findViewById(R.id.action4);
        TextView labelView = (TextView) root.findViewById(R.id.actionDone);
        iconView.setImageDrawable(target.getIcon());
        labelView.lambda$setTextAsync$0(target.getLabel());
        return root;
    }
}
