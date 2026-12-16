package com.luxin.yichuang.adapter;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.luxin.yichuang.R;
import com.luxin.yichuang.bean.LiveTaibenBean;
import com.six.common.base.BaseRecyclerAdapter;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TaibenEditAdapter extends BaseRecyclerAdapter<LiveTaibenBean.WordsBean> {
    public int a;
    public boolean b;
    public b c;
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnTouchListener f24f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                TaibenEditAdapter.this.d = motionEvent.getY();
            }
            if (motionEvent.getAction() == 2) {
                TaibenEditAdapter.this.e = motionEvent.getY();
            }
            if ((view.canScrollVertically(1) && TaibenEditAdapter.this.d - TaibenEditAdapter.this.e > 0.0f) || (view.canScrollVertically(-1) && TaibenEditAdapter.this.e - TaibenEditAdapter.this.d > 0.0f)) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                if (motionEvent.getAction() == 1) {
                    view.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface b {
        void a(int i, String str, View view);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements TextWatcher {
        public View a;
        public int b;

        public c(View view, int i) {
            this.a = view;
            this.b = i;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TaibenEditAdapter.this.b) {
                return;
            }
            TaibenEditAdapter.this.b = true;
            if (editable != null && TaibenEditAdapter.this.c != null) {
                TaibenEditAdapter.this.c.a(this.b, editable.toString(), this.a);
            }
            TaibenEditAdapter.this.b = false;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public TaibenEditAdapter(@Nullable List<LiveTaibenBean.WordsBean> list) {
        super(R.layout.item_taiben_edit, list);
        this.a = -1;
        this.b = false;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f24f = new a();
    }

    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void convert(BaseViewHolder baseViewHolder, LiveTaibenBean.WordsBean wordsBean) {
        EditText editText = (EditText) baseViewHolder.getView(R.id.et_custom_words);
        EditText editText2 = (EditText) baseViewHolder.getView(R.id.et_content);
        editText2.setOnTouchListener(this.f24f);
        if (editText.getTag() instanceof TextWatcher) {
            editText.removeTextChangedListener((TextWatcher) editText.getTag());
        }
        if (editText2.getTag() instanceof TextWatcher) {
            editText2.removeTextChangedListener((TextWatcher) editText2.getTag());
        }
        View view = baseViewHolder.getView(R.id.view_top_margin);
        if (getItemPosition(wordsBean) == 0) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
        if (wordsBean.getWordsTypeId() == 0) {
            baseViewHolder.setText(2131365531, "自定义");
            baseViewHolder.setText(R.id.et_custom_words, wordsBean.getWordsName());
        } else {
            baseViewHolder.setText(2131365531, wordsBean.getWordsName());
        }
        baseViewHolder.setText(R.id.et_content, wordsBean.getContent());
        baseViewHolder.getView(R.id.view_placeholder).setVisibility(wordsBean.getWordsTypeId() > 0 ? 0 : 8);
        ((EditText) baseViewHolder.getView(R.id.et_custom_words)).setVisibility(wordsBean.getWordsTypeId() <= 0 ? 0 : 8);
        baseViewHolder.setBackgroundResource(R.id.ll_words, this.a == getItemPosition(wordsBean) ? R.drawable.shape_taiben_tip_1 : R.drawable.shape_main_radios_5);
        c cVar = new c(editText, getItemPosition(wordsBean));
        editText.addTextChangedListener(cVar);
        editText.setTag(cVar);
        c cVar2 = new c(editText2, getItemPosition(wordsBean));
        editText2.addTextChangedListener(cVar2);
        editText2.setTag(cVar2);
    }

    public int i() {
        return this.a;
    }

    public void j(b bVar) {
        this.c = bVar;
    }

    public void k(int i) {
        this.a = i;
    }

    public void onViewAttachedToWindow(BaseViewHolder baseViewHolder) {
        super.onViewAttachedToWindow(baseViewHolder);
        EditText editText = (EditText) baseViewHolder.getView(R.id.et_content);
        editText.setEnabled(false);
        editText.setEnabled(true);
    }
}
