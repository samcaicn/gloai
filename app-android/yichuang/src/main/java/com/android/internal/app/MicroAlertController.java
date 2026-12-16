package com.android.internal.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class MicroAlertController extends AlertController {
    public MicroAlertController(Context context, DialogInterface di, Window window) {
        super(context, di, window);
    }

    @Override // com.android.internal.app.AlertController
    protected void setupContent(ViewGroup contentPanel) {
        this.mScrollView = (ScrollView) this.mWindow.findViewById(R.id.sweep);
        this.mMessageView = (TextView) contentPanel.findViewById(R.id.message);
        if (this.mMessageView == null) {
            return;
        }
        if (this.mMessage != null) {
            this.mMessageView.lambda$setTextAsync$0(this.mMessage);
            return;
        }
        this.mMessageView.setVisibility(8);
        contentPanel.removeView(this.mMessageView);
        if (this.mListView != null) {
            View topPanel = this.mScrollView.findViewById(16909680);
            ((ViewGroup) topPanel.getParent()).removeView(topPanel);
            FrameLayout.LayoutParams topParams = new FrameLayout.LayoutParams(topPanel.getLayoutParams());
            topParams.gravity = 48;
            topPanel.setLayoutParams(topParams);
            View buttonPanel = this.mScrollView.findViewById(R.id.clock);
            ((ViewGroup) buttonPanel.getParent()).removeView(buttonPanel);
            FrameLayout.LayoutParams buttonParams = new FrameLayout.LayoutParams(buttonPanel.getLayoutParams());
            buttonParams.gravity = 80;
            buttonPanel.setLayoutParams(buttonParams);
            ViewGroup scrollParent = (ViewGroup) this.mScrollView.getParent();
            int childIndex = scrollParent.indexOfChild(this.mScrollView);
            scrollParent.removeViewAt(childIndex);
            scrollParent.addView(this.mListView, new ViewGroup.LayoutParams(-1, -1));
            scrollParent.addView(topPanel);
            scrollParent.addView(buttonPanel);
            return;
        }
        contentPanel.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.app.AlertController
    public void setupTitle(ViewGroup topPanel) {
        super.setupTitle(topPanel);
        if (topPanel.getVisibility() == 8) {
            topPanel.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.app.AlertController
    public void setupButtons(ViewGroup buttonPanel) {
        super.setupButtons(buttonPanel);
        if (buttonPanel.getVisibility() == 8) {
            buttonPanel.setVisibility(4);
        }
    }
}
