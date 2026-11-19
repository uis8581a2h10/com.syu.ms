package k0;

import android.app.ActivityManager;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.ProxyProperties;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import app.App;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class kk extends nt {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f7239u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7241c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7244f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f7240b = {CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, 100, 120, 200, 300, 400, 500, CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, 700, 800, MediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR, 1000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7242d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f7243e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 2}, new int[]{16, 6}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f7245g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f7246h = {new int[]{1, 0}, new int[]{2, 3}, new int[]{3, 4}, new int[]{6, 6}, new int[]{8, 54}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{16, 16}, new int[]{22, 29}, new int[]{23, 30}, new int[]{24, 31}, new int[]{44, 2}, new int[]{47, 9}, new int[]{49, 14}, new int[]{55, 1}, new int[]{61, 54}, new int[]{71, 74}, new int[]{72, 75}, new int[]{75, 21}, new int[]{76, 18}, new int[]{97, 63}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7247i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f7248j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f7249k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7250l = 255;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f7251m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7252n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f7253o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f7254p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte f7255q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f7256r = new e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o1.g0 f7257s = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f7258t = 1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kk kkVar = kk.this;
            kkVar.f7247i = 0;
            kkVar.f7248j = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = kk.this.f7250l;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 == 13) {
                    z.k.s(227, 2, i.a.Theme_actionModeWebSearchDrawable, 1, 7);
                } else if (i2 == 13) {
                    z.k.s(227, 2, i.a.Theme_actionModeWebSearchDrawable, 1, 5);
                }
                kk.this.f7250l = u0.b.D;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(kk.this.f7254p);
            kk kkVar = kk.this;
            kkVar.f7252n = 5;
            kkVar.f7247i = 0;
            kkVar.f7248j = 0;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kk kkVar = kk.this;
            int i2 = kkVar.f7252n - 1;
            kkVar.f7252n = i2;
            if (i2 > 0) {
                return;
            }
            l0.b0.p0(kkVar.f7254p);
            kk.this.f7252n = 5;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            kk kkVar = kk.this;
            byte b2 = (byte) (kkVar.f7255q + 1);
            kkVar.f7255q = b2;
            if (b2 > 5) {
                l0.b0.o0(kkVar.f7256r);
                kk.this.f7255q = (byte) 0;
            }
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
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        u0.c.f17381m.a(this.f7253o, 1);
        this.f7257s.a();
        d3(this.f7257s.b(1, 0));
        if (pt.f9195c == 108) {
            u0.c.f17369a.a(this.f7251m, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        String str;
        int[][] iArr;
        byte b2;
        int[][] iArr2;
        int i4;
        byte b3 = bArr[i2 + 1];
        if (b3 == -90) {
            st.z0(134, bArr[i2 + 2] & 255);
            return;
        }
        if (b3 == -48) {
            int i5 = i2 + 3;
            st.z0(118, (bArr[i5] >> 4) & 15);
            st.z0(119, (bArr[i5] >> 1) & 7);
            st.z0(120, (bArr[i5] >> 0) & 1);
            if (((bArr[i5] >> 1) & 7) == 1) {
                try {
                    str = new String(bArr, i2 + 4, 16, "UTF-16LE");
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                    str = ProxyProperties.LOCAL_EXCL_LIST;
                }
            } else {
                str = new String(bArr, i2 + 4, 16, Charset.forName("ascii"));
            }
            int i6 = (bArr[i5] >> 4) & 15;
            if (i6 == 1) {
                st.y0(121, str);
            } else if (i6 == 2) {
                st.y0(122, str);
            } else if (i6 == 3) {
                st.y0(123, str);
            } else if (i6 == 4) {
                st.y0(124, str);
            }
            int i7 = i2 + 20;
            st.z0(125, (bArr[i7] >> 7) & 1);
            st.z0(126, (bArr[i7] >> 6) & 1);
            st.z0(127, (bArr[i7] >> 5) & 1);
            st.z0(128, (bArr[i2 + 21] >> 0) & 15);
            int i8 = i2 + 22;
            st.z0(129, (bArr[i8] >> 7) & 1);
            st.z0(130, (bArr[i8] >> 0) & 15);
            int i9 = i2 + 23;
            st.z0(131, (bArr[i9] >> 7) & 1);
            st.z0(132, (bArr[i9] >> 3) & 7);
            st.z0(133, (bArr[i9] >> 0) & 7);
            return;
        }
        if (b3 == -24) {
            st.z0(Process.MEDIA_UID, (bArr[i2 + 3] & 255) - 1);
            return;
        }
        if (b3 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b3 == 65) {
            u0.d.R2(l0.h0.q(bArr[i2 + 2] & 255));
            u0.d.S2(l0.h0.q(bArr[i2 + 3] & 255));
            u0.d.T2(l0.h0.q(bArr[i2 + 4] & 255));
            u0.d.U2(l0.h0.q(bArr[i2 + 5] & 255));
            return;
        }
        if (b3 == 17) {
            this.f7242d = bArr[i2 + 4] & 255;
            int i10 = 0;
            while (true) {
                iArr = this.f7243e;
                if (i10 >= iArr.length) {
                    break;
                }
                int i11 = this.f7242d;
                if (i11 == iArr[i10][0]) {
                    if (i11 == 0) {
                        break;
                    }
                    this.f7241c = i10;
                    break;
                }
                i10++;
            }
            if (this.f7242d != 0 && (bArr[i2 + 5] & 255) != 0) {
                if (i10 >= iArr.length || (b2 = this.f7255q) != 0) {
                    return;
                }
                this.f7255q = (byte) (b2 + 1);
                l0.b0.l0(iArr[i10][1], 0);
                l0.b0.a(this.f7256r);
                return;
            }
            int i12 = this.f7241c;
            if (i12 != 255 && (bArr[i2 + 5] & 255) == 0) {
                l0.b0.l0(iArr[i12][1], 1);
                l0.b0.o0(this.f7256r);
                this.f7255q = (byte) 0;
            }
            this.f7241c = 255;
            return;
        }
        if (b3 == 18) {
            byte b4 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b4 >> 6) & 1);
                st.z0(2, (b4 >> 7) & 1);
            } else {
                st.z0(1, (b4 >> 7) & 1);
                st.z0(2, (b4 >> 6) & 1);
            }
            st.z0(3, (b4 >> 5) & 1);
            st.z0(4, (b4 >> 4) & 1);
            st.z0(5, (b4 >> 3) & 1);
            st.z0(0, (b4 >> 2) & 1);
            return;
        }
        if (b3 == 22) {
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255));
            st.z0(100, ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255));
            st.z0(101, ((bArr[i2 + 7] & 255) << 8) | (bArr[i2 + 8] & 255));
            st.z0(102, ((bArr[i2 + 9] & 255) << 16) | ((bArr[i2 + 10] & 255) << 8) | (bArr[i2 + 11] & 255));
            st.z0(103, ((bArr[i2 + 12] & 255) << 8) | (bArr[i2 + 13] & 255));
            byte b5 = bArr[i2 + 14];
            st.z0(104, b5 & 3 & 255);
            st.z0(105, (b5 >> 2) & 3 & 255);
            st.z0(106, (b5 >> 4) & 3 & 255);
            st.z0(107, (b5 >> 6) & 1 & 255);
            st.z0(108, (b5 >> 7) & 1 & 255);
            int i13 = bArr[i2 + 15] & 255;
            if (i13 < 0) {
                i13 = 0;
            } else if (i13 > 10) {
                i13 = 10;
            }
            st.z0(109, this.f7240b[i13]);
            return;
        }
        if (b3 == 23) {
            st.z0(110, ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255));
            st.z0(111, ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255));
            st.z0(112, ((bArr[i2 + 7] & 255) << 16) | ((bArr[i2 + 8] & 255) << 8) | (bArr[i2 + 9] & 255));
            st.z0(113, ((bArr[i2 + 10] & 255) << 8) | (bArr[i2 + 11] & 255));
            st.z0(114, ((bArr[i2 + 12] & 255) << 16) | ((bArr[i2 + 13] & 255) << 8) | (bArr[i2 + 14] & 255));
            st.z0(115, (bArr[i2 + 16] & 255) | ((bArr[i2 + 15] & 255) << 8));
            return;
        }
        if (b3 == 33) {
            int i14 = bArr[i2 + 2] & 255;
            int i15 = bArr[i2 + 3] & 255;
            this.f7245g = i14 & 255;
            int i16 = 0;
            while (true) {
                iArr2 = this.f7246h;
                if (i16 >= iArr2.length) {
                    break;
                }
                int i17 = this.f7245g;
                if (i17 == iArr2[i16][0]) {
                    if (i17 == 0) {
                        break;
                    }
                    this.f7244f = i16;
                    break;
                }
                i16++;
            }
            if (this.f7245g == 97) {
                if ((i15 & 255) == 1) {
                    c3();
                    return;
                }
                return;
            }
            int i18 = i15 & 255;
            if (i18 == 1) {
                if (i16 < iArr2.length) {
                    l0.b0.l0(iArr2[i16][1], 0);
                    return;
                }
                return;
            } else {
                if (i18 == 0) {
                    int i19 = this.f7244f;
                    if (i19 < iArr2.length && i19 != 255) {
                        l0.b0.l0(iArr2[i19][1], 1);
                    }
                    this.f7244f = 255;
                    return;
                }
                return;
            }
        }
        if (b3 != 34) {
            return;
        }
        byte b6 = bArr[i2 + 2];
        byte b7 = bArr[i2 + 3];
        if (b6 != 1) {
            if (b6 == 2 && b7 != (i4 = this.f7248j)) {
                if (b7 > i4) {
                    for (int i20 = 0; i20 < b7 - this.f7248j; i20++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                } else if (b7 < i4) {
                    for (int i21 = 0; i21 < this.f7248j - b7; i21++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                }
                this.f7248j = b7;
                return;
            }
            return;
        }
        int i22 = this.f7247i;
        if (b7 != i22) {
            if (b7 > i22) {
                for (int i23 = 0; i23 < b7 - this.f7247i; i23++) {
                    l0.b0.l0(7, 0);
                }
                l0.b0.l0(7, 1);
            } else if (b7 < i22) {
                for (int i24 = 0; i24 < this.f7247i - b7; i24++) {
                    l0.b0.l0(8, 0);
                }
                l0.b0.l0(8, 1);
            }
            this.f7247i = b7;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f7257s.j();
        u0.c.f17381m.d(this.f7253o);
        l0.b0.p0(this.f7254p);
        u0.c.f17369a.d(this.f7251m);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 135) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1005 && iArr != null && iArr.length > 0) {
            if (iArr[0] <= 2) {
                iArr[0] = iArr[0] + 1;
            }
            if (iArr[0] < 1) {
                iArr[0] = 1;
            } else if (iArr[0] > 3) {
                iArr[0] = 3;
            }
            d3(iArr[0]);
        }
    }

    public String b3() {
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

    public final void c3() {
        if (b3().equals("com.syu.carinfo.honda.Act_WC_CarCD_AoDeSai")) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", "com.syu.carinfo.honda.Act_WC_CarCD_AoDeSai");
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(268435456);
        App.c().startActivity(intent);
    }

    public final void d3(int i2) {
        f7239u = i2;
        z.k.s(227, 2, -14, (byte) i2, -1);
        int iB = this.f7257s.b(1, 0);
        int i3 = f7239u;
        if (iB != i3) {
            this.f7257s.g(1, i3);
        }
    }
}
