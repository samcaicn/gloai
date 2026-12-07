package com.yunke.home.databinding;
public final class FragmentInteractionSoundRecordingBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private FragmentInteractionSoundRecordingBinding(androidx.constraintlayout.widget.ConstraintLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.home.databinding.FragmentInteractionSoundRecordingBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.home.databinding.FragmentInteractionSoundRecordingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p1));
        }
    }

    public static com.yunke.home.databinding.FragmentInteractionSoundRecordingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentInteractionSoundRecordingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentInteractionSoundRecordingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentInteractionSoundRecordingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_interaction_sound_recording, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentInteractionSoundRecordingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
