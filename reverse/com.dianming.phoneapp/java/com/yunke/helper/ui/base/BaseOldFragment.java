package com.yunke.helper.ui.base;
public abstract class BaseOldFragment extends androidx.fragment.app.Fragment {
    public android.view.View a;
    public android.content.Context b;
    public android.view.inputmethod.InputMethodManager c;
    private boolean d;

    public BaseOldFragment()
    {
        return;
    }

    public void m()
    {
        if ((this.getActivity().getWindow().getAttributes().softInputMode != 2) && (this.getActivity().getCurrentFocus() != null)) {
            this.c.hideSoftInputFromWindow(this.getActivity().getCurrentFocus().getWindowToken(), 2);
        }
        return;
    }

    public abstract void n();

    public abstract android.view.View o();

    public void onActivityCreated(android.os.Bundle p2)
    {
        super.onActivityCreated(p2);
        if (!this.d) {
            this.n();
            this.d = 1;
            this.c = ((android.view.inputmethod.InputMethodManager) this.getActivity().getSystemService("input_method"));
            return;
        } else {
            return;
        }
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        this.b = this.getActivity();
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        android.view.View v1_0 = this.a;
        if (v1_0 != null) {
            android.view.View v1_3 = ((android.view.ViewGroup) v1_0.getParent());
            if (v1_3 != null) {
                v1_3.removeView(this.a);
            }
        } else {
            this.a = this.o();
        }
        return this.a;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onResume()
    {
        super.onResume();
        return;
    }
}
