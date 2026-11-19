package com.android.internal.view.menu;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f1347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f1348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f1349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f1350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f1351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f1352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f1353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f1355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayoutInflater f1358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1359m;

    private LayoutInflater getInflater() {
        if (this.f1358l == null) {
            this.f1358l = LayoutInflater.from(this.mContext);
        }
        return this.f1358l;
    }

    @Override // com.android.internal.view.menu.g.a
    public void b(d dVar, int i2) {
        this.f1347a = dVar;
        this.f1357k = i2;
        setVisibility(dVar.isVisible() ? 0 : 8);
        setTitle(dVar.f(this));
        setCheckable(dVar.isCheckable());
        k(dVar.t(), dVar.d());
        setIcon(dVar.getIcon());
        setEnabled(dVar.isEnabled());
    }

    @Override // com.android.internal.view.menu.g.a
    public boolean e() {
        return false;
    }

    @Override // com.android.internal.view.menu.g.a
    public d getItemData() {
        return this.f1347a;
    }

    public final void h() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(17367126, (ViewGroup) this, false);
        this.f1351e = checkBox;
        addView(checkBox);
    }

    public final void i() {
        ImageView imageView = (ImageView) getInflater().inflate(17367127, (ViewGroup) this, false);
        this.f1348b = imageView;
        addView(imageView, 0);
    }

    public final void j() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(17367129, (ViewGroup) this, false);
        this.f1349c = radioButton;
        addView(radioButton);
    }

    public void k(boolean z2, char c2) {
        int i2 = (z2 && this.f1347a.t()) ? 0 : 8;
        if (i2 == 0) {
            this.f1352f.setText(this.f1347a.e());
        }
        if (this.f1352f.getVisibility() != i2) {
            this.f1352f.setVisibility(i2);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setBackgroundDrawable(this.f1353g);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f1350d = textView;
        int i2 = this.f1354h;
        if (i2 != -1) {
            textView.setTextAppearance(this.f1355i, i2);
        }
        this.f1352f = (TextView) findViewById(16909009);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        d dVar = this.f1347a;
        if (dVar == null || !dVar.hasSubMenu()) {
            return;
        }
        accessibilityNodeInfo.setCanOpenPopup(true);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.f1348b != null && this.f1356j) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1348b.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f1349c == null && this.f1351e == null) {
            return;
        }
        if (this.f1347a.j()) {
            if (this.f1349c == null) {
                j();
            }
            compoundButton = this.f1349c;
            view = this.f1351e;
        } else {
            if (this.f1351e == null) {
                h();
            }
            compoundButton = this.f1351e;
            view = this.f1349c;
        }
        if (!z2) {
            CheckBox checkBox = this.f1351e;
            if (checkBox != null) {
                checkBox.setVisibility(8);
            }
            RadioButton radioButton = this.f1349c;
            if (radioButton != null) {
                radioButton.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.f1347a.isChecked());
        int i2 = z2 ? 0 : 8;
        if (compoundButton.getVisibility() != i2) {
            compoundButton.setVisibility(i2);
        }
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        view.setVisibility(8);
    }

    public void setChecked(boolean z2) {
        Checkable checkable;
        if (this.f1347a.j()) {
            if (this.f1349c == null) {
                j();
            }
            checkable = this.f1349c;
        } else {
            if (this.f1351e == null) {
                h();
            }
            checkable = this.f1351e;
        }
        checkable.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f1359m = z2;
        this.f1356j = z2;
    }

    public void setIcon(Drawable drawable) {
        boolean z2 = this.f1347a.s() || this.f1359m;
        if (z2 || this.f1356j) {
            ImageView imageView = this.f1348b;
            if (imageView == null && drawable == null && !this.f1356j) {
                return;
            }
            if (imageView == null) {
                i();
            }
            if (drawable == null && !this.f1356j) {
                this.f1348b.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f1348b;
            if (!z2) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f1348b.getVisibility() != 0) {
                this.f1348b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f1350d.getVisibility() != 8) {
                this.f1350d.setVisibility(8);
            }
        } else {
            this.f1350d.setText(charSequence);
            if (this.f1350d.getVisibility() != 0) {
                this.f1350d.setVisibility(0);
            }
        }
    }
}
