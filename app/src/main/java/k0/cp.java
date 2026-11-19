package k0;

import android.app.ActivityManager;
import android.content.Intent;
import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class cp extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4182c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4183d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 2}, new int[]{6, 18}, new int[]{7, 12}, new int[]{33, 40}, new int[]{34, 54}, new int[]{35, 1}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4184e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4185f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f4186g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4187h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f4188i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f4189j = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f4190k = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.H();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(cp.this.f4189j);
            cp.this.f4187h = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            cp cpVar = cp.this;
            int i2 = cpVar.f4187h - 1;
            cpVar.f4187h = i2;
            if (i2 <= 0) {
                l0.b0.p0(cpVar.f4189j);
                cp.this.f4187h = 5;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                switch (pt.f9191a) {
                    case 2163141:
                        z.k.s(227, 198, 2, 40, 2);
                        break;
                    case 2294213:
                        z.k.s(227, 198, 2, 40, 0);
                        break;
                    case 6947270:
                        z.k.s(227, 198, 2, 40, 3);
                        break;
                    case 7012806:
                        z.k.s(227, 198, 2, 40, 1);
                        break;
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -58, 6, time.year + DrmManagerClient.ERROR_UNKNOWN, time.month + 1, time.monthDay, time.hour, time.minute, (!DateFormat.is24HourFormat(App.c()) ? 1 : 0) << 6);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
        otVar.f8832i = 1;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        w0.e.f17810a.a(this.f4186g, 1);
        w0.e.f17814e.a(this.f4186g, 1);
        u0.c.f17388t.a(this.f4186g, 1);
        u0.c.f17387s.a(this.f4186g, 1);
        u0.c.f17369a.a(this.f4186g, 1);
        u0.c.f17381m.a(this.f4188i, 1);
        st.A(this.f4190k);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f4182c = b3 & 255;
            int i4 = 0;
            while (true) {
                iArr = this.f4183d;
                if (i4 >= iArr.length) {
                    break;
                }
                int i5 = this.f4182c;
                if (i5 == iArr[i4][0]) {
                    if (i5 == 0) {
                        break;
                    }
                    this.f4181b = i4;
                    break;
                }
                i4++;
            }
            int i6 = b4 & 255;
            if (i6 == 1) {
                if (i4 < iArr.length) {
                    l0.b0.l0(iArr[i4][1], 0);
                    return;
                }
                return;
            } else {
                if (i6 == 0) {
                    int i7 = this.f4181b;
                    if (i7 < iArr.length && i7 != 255) {
                        l0.b0.l0(iArr[i7][1], 1);
                    }
                    this.f4181b = 255;
                }
                return;
            }
        }
        if (b2 == 39) {
            int i8 = i2 + 2;
            st.z0(10, (bArr[i8] >> 7) & 1);
            st.z0(11, (bArr[i8] >> 6) & 1);
            st.z0(12, (bArr[i8] >> 5) & 1);
            st.z0(13, (bArr[i8] >> 4) & 1);
            st.z0(14, (bArr[i8] >> 2) & 1);
            st.z0(15, (bArr[i8] >> 1) & 1);
            st.z0(16, (bArr[i8] >> 0) & 1);
            int i9 = i2 + 3;
            st.z0(18, (bArr[i9] >> 7) & 1);
            st.z0(19, (bArr[i9] >> 6) & 1);
            st.z0(20, (bArr[i9] >> 5) & 1);
            st.z0(49, (bArr[i9] >> 5) & 1);
            st.z0(21, (bArr[i9] >> 0) & 15);
            int i10 = i2 + 4;
            int i11 = bArr[i10] & 255;
            int i12 = i2 + 5;
            int i13 = bArr[i12] & 255;
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i11 = bArr[i12] & 255;
                i13 = bArr[i10] & 255;
            }
            if (i11 == 0) {
                st.z0(27, -2);
            } else if (i11 == 127) {
                st.z0(27, -1);
            } else if (i11 != 255) {
                st.z0(27, i11);
            } else {
                st.z0(27, -3);
            }
            if (i13 == 0) {
                st.z0(28, -2);
            } else if (i13 == 127) {
                st.z0(28, -1);
            } else if (i13 != 255) {
                st.z0(28, i13);
            } else {
                st.z0(28, -3);
            }
            int i14 = i2 + 6;
            st.z0(54, (bArr[i14] >> 7) & 1);
            st.z0(52, (bArr[i14] >> 6) & 1);
            st.z0(74, (bArr[i14] >> 5) & 1);
            st.z0(33, (bArr[i14] >> 4) & 1);
            st.z0(37, (bArr[i14] >> 3) & 1);
            int i15 = i2 + 7;
            st.z0(29, (bArr[i15] >> 4) & 15);
            st.z0(30, (bArr[i15] >> 0) & 15);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 7800);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 53) {
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i16 = i2 + 2;
                l0.c0.b((bArr[i16] >> 5) & 1, (bArr[i16] >> 4) & 1, 0);
            } else {
                int i17 = i2 + 2;
                l0.c0.a((bArr[i17] >> 5) & 1, (bArr[i17] >> 4) & 1, 0);
            }
            st.z0(121, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(122, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
            st.z0(123, bArr[i2 + 12] & 255);
            int i18 = i2 + 13;
            st.z0(124, (bArr[i18] >> 7) & 1);
            st.z0(125, (bArr[i18] >> 6) & 1);
            int i19 = bArr[i2 + 8] & 255;
            int i20 = SystemProperties.getInt("persist.fyt.temperature", 0);
            if (i19 == 0) {
                u0.d.A3(0);
                return;
            } else {
                u0.d.B3(i20 == 1 ? (((i19 * 9) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) | 268435456) & (-1) : (i19 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                return;
            }
        }
        if (b2 == 54) {
            st.z0(126, ((bArr[i2 + 2] << 8) & 65280) | (255 & bArr[i2 + 3]));
            st.z0(127, bArr[i2 + 4]);
            st.z0(128, bArr[i2 + 5]);
            st.z0(129, bArr[i2 + 6]);
            return;
        }
        if (b2 == 56) {
            int i21 = i2 + 2;
            st.z0(98, (bArr[i21] >> 0) & 1);
            st.z0(99, (bArr[i21] >> 1) & 1);
            st.z0(100, (bArr[i21] >> 2) & 3);
            st.z0(101, (bArr[i21] >> 4) & 3);
            st.z0(102, (bArr[i21] >> 6) & 3);
            int i22 = i2 + 3;
            st.z0(103, (bArr[i22] >> 0) & 3);
            st.z0(104, (bArr[i22] >> 3) & 1);
            int i23 = i2 + 4;
            st.z0(105, (bArr[i23] >> 0) & 1);
            st.z0(106, (bArr[i23] >> 1) & 3);
            st.z0(107, (bArr[i23] >> 3) & 1);
            st.z0(108, (bArr[i23] >> 4) & 1);
            st.z0(109, (bArr[i23] >> 5) & 3);
            st.z0(110, (bArr[i23] >> 7) & 1);
            int i24 = i2 + 5;
            st.z0(111, (bArr[i24] >> 0) & 1);
            st.z0(112, (bArr[i24] >> 1) & 1);
            st.z0(113, (bArr[i24] >> 2) & 1);
            st.z0(114, (bArr[i24] >> 3) & 1);
            st.z0(115, (bArr[i24] >> 4) & 1);
            st.z0(116, 3 & (bArr[i24] >> 5));
            st.z0(117, (bArr[i24] >> 7) & 1);
            st.z0(118, (bArr[i2 + 6] >> 0) & 255);
            st.z0(119, (bArr[i2 + 7] >> 0) & 255);
            return;
        }
        if (b2 == 57) {
            int i25 = i2 + 2;
            st.z0(120, 255 & bArr[i25]);
            if (this.f4184e != bArr[i25]) {
                byte b5 = bArr[i25];
                this.f4184e = b5;
                if (b5 != 0) {
                    if (a3().equals("com.syu.carinfo.rzc.sanlin.LZGmAllOnstar")) {
                        return;
                    }
                    b3();
                    this.f4185f = true;
                    return;
                }
                if (a3().equals("com.syu.carinfo.rzc.sanlin.LZGmAllOnstar") && this.f4185f) {
                    l0.b0.l0(6, 0);
                    l0.b0.l0(6, 1);
                    return;
                }
                return;
            }
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i26 = i2 + 2;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 3;
                int i29 = bArr[i28] & 255;
                int i30 = i2 + 4;
                int i31 = bArr[i30] & 255;
                int i32 = i2 + 5;
                int i33 = bArr[i32] & 255;
                if (i27 == 0 && i29 == 0 && i31 == 0 && i33 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i27 || l0.c0.f13058h != i29 || l0.c0.f13059i != i31 || l0.c0.f13060j != i33) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i27;
                l0.c0.f13058h = i29;
                l0.c0.f13059i = i31;
                l0.c0.f13060j = i33;
                u0.d.D2(l0.c0.E0(bArr[i26] & 255));
                u0.d.E2(l0.c0.E0(bArr[i28] & 255));
                u0.d.F2(l0.c0.E0(bArr[i30] & 255));
                u0.d.G2(l0.c0.E0(bArr[i32] & 255));
                break;
            case 36:
                byte b6 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b6 >> 7) & 1);
                    st.z0(2, (b6 >> 6) & 1);
                } else {
                    st.z0(1, (b6 >> 6) & 1);
                    st.z0(2, (b6 >> 7) & 1);
                }
                st.z0(4, (b6 >> 5) & 1);
                st.z0(3, (b6 >> 4) & 1);
                st.z0(5, (b6 >> 3) & 1);
                st.z0(0, (b6 >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f4188i);
        l0.b0.p0(this.f4189j);
        st.r0(this.f4190k);
        w0.e.f17810a.d(this.f4186g);
        w0.e.f17814e.d(this.f4186g);
        u0.c.f17388t.d(this.f4186g);
        u0.c.f17387s.d(this.f4186g);
        u0.c.f17369a.d(this.f4186g);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 130) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 200, 2, iArr[0], iArr[1]);
        }
    }

    public String a3() {
        List<ActivityManager.RunningTaskInfo> runningTasks = a.f.d().getRunningTasks(2);
        if (runningTasks == null || runningTasks.size() <= 0) {
            return null;
        }
        try {
            return runningTasks.get(0).topActivity.getClassName();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void b3() {
        if (a3().equals("com.syu.carinfo.rzc.sanlin.LZGmAllOnstar")) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.sanlin.LZGmAllOnstar");
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(268435456);
        App.c().startActivity(intent);
    }
}
