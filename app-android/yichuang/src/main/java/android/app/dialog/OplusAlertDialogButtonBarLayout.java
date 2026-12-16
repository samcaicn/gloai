package android.app.dialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.oplus.internal.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAlertDialogButtonBarLayout extends LinearLayout {
    private View mButDivider1;
    private View mButDivider2;
    private int mButDividerSize;
    private View mContentPanel;
    private Context mContext;
    private View mCustomPanel;
    private boolean mForceVertical;
    private int mHorButDividerVerMargin;
    private int mHorButHorPadding;
    private int mHorButPanelMinHeight;
    private Button mNegButton;
    private Button mNeuButton;
    private View mParentView;
    private Button mPosButton;
    private View mTopPanel;
    private int mVerButDividerHorMargin;
    private int mVerButDividerVerMargin;
    private int mVerButHorPadding;
    private int mVerButMinHeight;
    private int mVerButPaddingOffset;
    private int mVerButVerPadding;
    private int mVerNegButVerPaddingOffset;
    private int mVerPaddingBottom;

    public OplusAlertDialogButtonBarLayout(Context context) {
        super(context, null);
    }

    public OplusAlertDialogButtonBarLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public OplusAlertDialogButtonBarLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        this.mContext = context;
        this.mHorButHorPadding = this.mContext.getResources().getDimensionPixelSize(201654481);
        this.mVerButHorPadding = this.mContext.getResources().getDimensionPixelSize(201654482);
        this.mButDividerSize = this.mContext.getResources().getDimensionPixelSize(201654297);
        this.mVerButMinHeight = this.mContext.getResources().getDimensionPixelSize(201654303);
        this.mVerButPaddingOffset = this.mContext.getResources().getDimensionPixelSize(201654308);
        this.mVerButVerPadding = this.mContext.getResources().getDimensionPixelSize(201654483);
        this.mVerButDividerHorMargin = this.mContext.getResources().getDimensionPixelSize(201654484);
        this.mVerButDividerVerMargin = this.mContext.getResources().getDimensionPixelSize(201654485);
        this.mHorButDividerVerMargin = this.mContext.getResources().getDimensionPixelSize(201654486);
        this.mHorButPanelMinHeight = this.mContext.getResources().getDimensionPixelSize(201654487);
        TypedArray typedArray = this.mContext.obtainStyledAttributes(attrs, R.styleable.OplusAlertDialogButtonBarLayout);
        this.mForceVertical = typedArray.getBoolean(0, false);
        this.mVerNegButVerPaddingOffset = typedArray.getDimensionPixelOffset(1, 0);
        typedArray.recycle();
    }

    public void setForceVertical(boolean forceVertical) {
        this.mForceVertical = forceVertical;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        initView();
        if (this.mForceVertical || needSetButVertical(getMeasuredWidth())) {
            if (!isVertical()) {
                setButtonsVertical();
            }
            resetVerButsPadding();
            resetVerButsBackground();
            resetVerDividerVisibility();
            resetVerPaddingBottom();
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        if (isVertical()) {
            setButtonsHorizontal();
        }
        resetHorDividerVisibility();
        resetHorPaddingBottom();
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    private void initView() {
        if (this.mPosButton == null || this.mNegButton == null || this.mNeuButton == null || this.mButDivider1 == null || this.mButDivider2 == null || this.mParentView == null || this.mTopPanel == null || this.mContentPanel == null || this.mCustomPanel == null) {
            this.mPosButton = (Button) findViewById(android.R.id.button1);
            this.mNegButton = (Button) findViewById(android.R.id.button2);
            this.mNeuButton = (Button) findViewById(android.R.id.button3);
            this.mButDivider1 = findViewById(201457824);
            this.mButDivider2 = findViewById(201457825);
            this.mParentView = (View) getParent();
            this.mTopPanel = this.mParentView.findViewById(16909680);
            this.mContentPanel = this.mParentView.findViewById(android.R.id.date_picker_header_date);
            this.mCustomPanel = this.mParentView.findViewById(android.R.id.expand_activities_button);
        }
    }

    private boolean needSetButVertical(int parentWidth) {
        int buttonCount = getButtonCount();
        if (buttonCount == 0) {
            return false;
        }
        int buttonWidth = ((parentWidth - ((buttonCount - 1) * this.mButDividerSize)) / buttonCount) - (this.mHorButHorPadding * 2);
        int posButWidth = getBtnTextMeasureLength(this.mPosButton);
        int negButWidth = getBtnTextMeasureLength(this.mNegButton);
        int neuButWidth = getBtnTextMeasureLength(this.mNeuButton);
        return posButWidth > buttonWidth || negButWidth > buttonWidth || neuButWidth > buttonWidth;
    }

    private int getBtnTextMeasureLength(Button btn) {
        if (btn != null && btn.getVisibility() == 0) {
            if (btn.isAllCaps()) {
                return (int) btn.getPaint().measureText(btn.getText().toString().toUpperCase());
            }
            return (int) btn.getPaint().measureText(btn.getText().toString());
        }
        return 0;
    }

    private void setButtonsVertical() {
        setOrientation(1);
        setMinimumHeight(0);
        setNeuButVertical();
        setVerButDivider2();
        setNegButVertical();
        setVerButDivider1();
        setPosButVertical();
    }

    private void setPosButVertical() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mPosButton.getLayoutParams();
        params.weight = 0.0f;
        params.width = -1;
        params.height = -2;
        this.mPosButton.setLayoutParams(params);
        this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding);
        this.mPosButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
    }

    private void setNegButVertical() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mNegButton.getLayoutParams();
        params.weight = 0.0f;
        params.width = -1;
        params.height = -2;
        this.mNegButton.setLayoutParams(params);
        this.mNegButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
        this.mNegButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
        bringChildToFront(this.mNegButton);
    }

    private void setNeuButVertical() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mNeuButton.getLayoutParams();
        params.weight = 0.0f;
        params.width = -1;
        params.height = -2;
        this.mNeuButton.setLayoutParams(params);
        this.mNeuButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding);
        this.mNeuButton.setMinHeight(this.mVerButMinHeight);
        bringChildToFront(this.mNeuButton);
    }

    private void setVerButDivider1() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mButDivider1.getLayoutParams();
        params.width = -1;
        params.height = this.mButDividerSize;
        params.setMarginStart(this.mVerButDividerHorMargin);
        params.setMarginEnd(this.mVerButDividerHorMargin);
        params.topMargin = this.mVerButDividerVerMargin;
        params.bottomMargin = 0;
        this.mButDivider1.setLayoutParams(params);
    }

    private void setVerButDivider2() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mButDivider2.getLayoutParams();
        params.width = -1;
        params.height = this.mButDividerSize;
        params.setMarginStart(this.mVerButDividerHorMargin);
        params.setMarginEnd(this.mVerButDividerHorMargin);
        params.topMargin = 0;
        params.bottomMargin = 0;
        this.mButDivider2.setLayoutParams(params);
        bringChildToFront(this.mButDivider2);
    }

    private void setButtonsHorizontal() {
        setOrientation(0);
        setMinimumHeight(this.mHorButPanelMinHeight);
        setHorButDivider1();
        setNeuButHorizontal();
        setHorButDivider2();
        setPosButHorizontal();
        setNegButHorizontal();
    }

    private void setPosButHorizontal() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mPosButton.getLayoutParams();
        params.weight = 1.0f;
        params.width = 0;
        params.height = -1;
        this.mPosButton.setLayoutParams(params);
        this.mPosButton.setPaddingRelative(this.mHorButHorPadding, 0, this.mHorButHorPadding, 0);
        this.mPosButton.setMinHeight(0);
        bringChildToFront(this.mPosButton);
    }

    private void setNegButHorizontal() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mNegButton.getLayoutParams();
        params.weight = 1.0f;
        params.width = 0;
        params.height = -1;
        this.mNegButton.setLayoutParams(params);
        this.mNegButton.setPaddingRelative(this.mHorButHorPadding, 0, this.mHorButHorPadding, 0);
        this.mNegButton.setMinHeight(0);
    }

    private void setNeuButHorizontal() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mNeuButton.getLayoutParams();
        params.weight = 1.0f;
        params.width = 0;
        params.height = -1;
        this.mNeuButton.setLayoutParams(params);
        this.mNeuButton.setPaddingRelative(this.mHorButHorPadding, 0, this.mHorButHorPadding, 0);
        this.mNeuButton.setMinHeight(0);
        bringChildToFront(this.mNeuButton);
    }

    private void setHorButDivider1() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mButDivider1.getLayoutParams();
        params.width = this.mButDividerSize;
        params.height = -1;
        params.setMarginStart(0);
        params.setMarginEnd(0);
        params.topMargin = this.mHorButDividerVerMargin;
        params.bottomMargin = this.mHorButDividerVerMargin;
        this.mButDivider1.setLayoutParams(params);
        bringChildToFront(this.mButDivider1);
    }

    private void setHorButDivider2() {
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.mButDivider2.getLayoutParams();
        params.width = this.mButDividerSize;
        params.height = -1;
        params.setMarginStart(0);
        params.setMarginEnd(0);
        params.topMargin = this.mHorButDividerVerMargin;
        params.bottomMargin = this.mHorButDividerVerMargin;
        this.mButDivider2.setLayoutParams(params);
        bringChildToFront(this.mButDivider2);
    }

    private void resetVerButsPadding() {
        if (this.mForceVertical) {
            if (hasContent(this.mNegButton)) {
                if (hasContent(this.mPosButton) || hasContent(this.mNeuButton) || hasContent(this.mTopPanel) || hasContent(this.mContentPanel) || hasContent(this.mCustomPanel)) {
                    this.mNegButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerNegButVerPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerNegButVerPaddingOffset);
                    this.mNegButton.setMinHeight(this.mVerButMinHeight + (this.mVerNegButVerPaddingOffset * 2));
                } else {
                    this.mNegButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding);
                    this.mNegButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
                }
            }
            if (hasContent(this.mNeuButton)) {
                if (hasContent(this.mNegButton)) {
                    if (hasContent(this.mPosButton) || hasContent(this.mTopPanel) || hasContent(this.mContentPanel) || hasContent(this.mCustomPanel)) {
                        this.mNeuButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                        this.mNeuButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
                    } else {
                        this.mNeuButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                        this.mNeuButton.setMinHeight(this.mVerButMinHeight + (this.mVerButPaddingOffset * 2));
                    }
                } else if (hasContent(this.mPosButton) || hasContent(this.mTopPanel) || hasContent(this.mContentPanel) || hasContent(this.mCustomPanel)) {
                    this.mNeuButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding);
                    this.mNeuButton.setMinHeight(this.mVerButMinHeight);
                } else {
                    this.mNeuButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding);
                    this.mNeuButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
                }
            }
            if (hasContent(this.mPosButton)) {
                if (hasContent(this.mTopPanel) || hasContent(this.mContentPanel) || hasContent(this.mCustomPanel)) {
                    if (hasContent(this.mNegButton)) {
                        if (hasContent(this.mNeuButton)) {
                            this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding);
                            this.mPosButton.setMinHeight(this.mVerButMinHeight);
                            return;
                        } else {
                            this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                            this.mPosButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
                            return;
                        }
                    }
                    if (hasContent(this.mNeuButton)) {
                        this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                        this.mPosButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
                        return;
                    } else {
                        this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding);
                        this.mPosButton.setMinHeight(this.mVerButMinHeight);
                        return;
                    }
                }
                if (hasContent(this.mNegButton)) {
                    if (hasContent(this.mNeuButton)) {
                        this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding);
                        this.mPosButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
                        return;
                    } else {
                        this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                        this.mPosButton.setMinHeight(this.mVerButMinHeight + (this.mVerButPaddingOffset * 2));
                        return;
                    }
                }
                if (hasContent(this.mNeuButton)) {
                    this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                    this.mPosButton.setMinHeight(this.mVerButMinHeight + (this.mVerButPaddingOffset * 2));
                    return;
                } else {
                    this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset, this.mVerButHorPadding, this.mVerButVerPadding);
                    this.mPosButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
                    return;
                }
            }
            return;
        }
        if (hasContent(this.mPosButton)) {
            if (hasContent(this.mNeuButton) || hasContent(this.mNegButton)) {
                this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding);
                this.mPosButton.setMinHeight(this.mVerButMinHeight);
            } else {
                this.mPosButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                this.mPosButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
            }
        }
        if (hasContent(this.mNeuButton)) {
            if (hasContent(this.mNegButton)) {
                this.mNeuButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding);
                this.mNeuButton.setMinHeight(this.mVerButMinHeight);
            } else {
                this.mNeuButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
                this.mNeuButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
            }
        }
        if (hasContent(this.mNegButton)) {
            this.mNegButton.setPaddingRelative(this.mVerButHorPadding, this.mVerButVerPadding, this.mVerButHorPadding, this.mVerButVerPadding + this.mVerButPaddingOffset);
            this.mNegButton.setMinHeight(this.mVerButMinHeight + this.mVerButPaddingOffset);
        }
    }

    private void resetVerButsBackground() {
        Button target;
        if (this.mForceVertical && !hasContent(this.mTopPanel) && !hasContent(this.mContentPanel) && !hasContent(this.mCustomPanel)) {
            if (getButtonCount() == 1) {
                if (hasContent(this.mPosButton)) {
                    target = this.mPosButton;
                } else {
                    target = hasContent(this.mNeuButton) ? this.mNeuButton : this.mNegButton;
                }
                target.setBackgroundResource(201850940);
                return;
            }
            if (getButtonCount() == 2) {
                Button target2 = hasContent(this.mPosButton) ? this.mPosButton : this.mNeuButton;
                target2.setBackgroundResource(201850940);
            } else if (getButtonCount() == 3) {
                Button target3 = this.mPosButton;
                target3.setBackgroundResource(201850940);
            }
        }
    }

    private void resetVerDividerVisibility() {
        if (this.mForceVertical) {
            if (getButtonCount() != 0) {
                if (hasContent(this.mNegButton)) {
                    if (hasContent(this.mNeuButton) || hasContent(this.mPosButton) || hasContent(this.mTopPanel) || hasContent(this.mContentPanel) || hasContent(this.mCustomPanel)) {
                        this.mButDivider1.setVisibility(8);
                        this.mButDivider2.setVisibility(0);
                        return;
                    } else {
                        this.mButDivider1.setVisibility(8);
                        this.mButDivider2.setVisibility(8);
                        return;
                    }
                }
                this.mButDivider1.setVisibility(8);
                this.mButDivider2.setVisibility(8);
                return;
            }
            this.mButDivider1.setVisibility(8);
            this.mButDivider2.setVisibility(8);
            return;
        }
        if (getButtonCount() != 0) {
            this.mButDivider1.setVisibility(4);
            this.mButDivider2.setVisibility(8);
        } else {
            this.mButDivider1.setVisibility(8);
            this.mButDivider2.setVisibility(8);
        }
    }

    private void resetHorDividerVisibility() {
        if (getButtonCount() == 2) {
            if (hasContent(this.mPosButton)) {
                this.mButDivider1.setVisibility(8);
                this.mButDivider2.setVisibility(0);
                return;
            } else {
                this.mButDivider1.setVisibility(0);
                this.mButDivider2.setVisibility(8);
                return;
            }
        }
        if (getButtonCount() == 3) {
            this.mButDivider1.setVisibility(0);
            this.mButDivider2.setVisibility(0);
        } else {
            this.mButDivider1.setVisibility(8);
            this.mButDivider2.setVisibility(8);
        }
    }

    private void resetVerPaddingBottom() {
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), this.mVerPaddingBottom);
    }

    private void resetHorPaddingBottom() {
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), 0);
    }

    private int getButtonCount() {
        int count = 0;
        if (hasContent(this.mPosButton)) {
            count = 0 + 1;
        }
        if (hasContent(this.mNegButton)) {
            count++;
        }
        if (hasContent(this.mNeuButton)) {
            return count + 1;
        }
        return count;
    }

    private boolean isVertical() {
        return getOrientation() == 1;
    }

    private boolean hasContent(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public void setVerButDividerVerMargin(int verButDividerVerMargin) {
        this.mVerButDividerVerMargin = verButDividerVerMargin;
    }

    public void setVerButVerPadding(int verButVerPadding) {
        this.mVerButVerPadding = verButVerPadding;
    }

    public void setVerNegButVerPaddingOffset(int verNegButVerPaddingOffset) {
        this.mVerNegButVerPaddingOffset = verNegButVerPaddingOffset;
    }

    public void setVerPaddingBottom(int verPaddingBottom) {
        this.mVerPaddingBottom = verPaddingBottom;
    }

    public void setVerButPaddingOffset(int verButPaddingOffset) {
        this.mVerButPaddingOffset = verButPaddingOffset;
    }
}
