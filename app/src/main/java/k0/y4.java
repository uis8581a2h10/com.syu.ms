package k0;

import android.media.MediaPlayer;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class y4 extends nt {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int[] f12400l = new int[19];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int[] f12401m = new int[19];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int[] f12402n = new int[19];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int[] f12403o = new int[19];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int[] f12404p = new int[19];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int[] f12405q = new int[4];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int[] f12406r = new int[19];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int[] f12407s = new int[19];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int[] f12408t = new int[19];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int[] f12409u = new int[19];

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int[] f12410v = new int[19];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f12411w;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12414d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f12412b = {CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, 100, 120, 200, 300, 400, 500, CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, 700, 800, MediaPlayer.MEDIA_INFO_TIMED_TEXT_ERROR, 1000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12415e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f12416f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, -1}, new int[]{4, 12}, new int[]{5, 18}, new int[]{6, 6}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 5}, new int[]{11, 2}, new int[]{12, -1}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o1.g0 f12417g = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12418h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f12419i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12420j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12421k = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17315f != 0) {
                z.k.s(227, 2, 45, 2, 41);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 13) {
                z.k.s(227, 2, -66, 1, 0);
            } else {
                z.k.s(227, 2, -66, 1, 1);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 3, -75, (byte) time.hour, (byte) time.minute, (byte) time.second);
        }
    }

    public static int a3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        if (i2 == 1) {
            return 9;
        }
        if (i2 == 2) {
            return 6;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 0;
        }
        return 3;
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
        otVar.f8831h = 1;
        otVar.f8838o = 0;
        this.f12417g.a();
        b3(this.f12417g.b(1, 0));
        if (pt.f9191a == 196774) {
            u0.c.f17369a.a(this.f12420j, 1);
            u0.c.f17381m.a(this.f12420j, 1);
            return;
        }
        st.A(this.f12421k);
        if (pt.a()) {
            u0.c.f17381m.a(this.f12419i, 1);
            st.A(l0.h0.f13104f);
            w0.e.f17810a.a(l0.h0.f13104f, 1);
            w0.e.f17814e.a(l0.h0.f13104f, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        byte b2 = bArr[i2 + 1];
        int i7 = 10;
        if (b2 == -128) {
            if (u0.b.D != 13) {
                st.z0(118, (bArr[i2 + 2] >> 3) & 1);
            }
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            byte b7 = bArr[i2 + 6];
            byte b8 = bArr[i2 + 7];
            byte b9 = bArr[i2 + 8];
            byte b10 = bArr[i2 + 9];
            byte b11 = bArr[i2 + 10];
            byte b12 = bArr[i2 + 11];
            byte b13 = bArr[i2 + 12];
            byte b14 = bArr[i2 + 13];
            byte b15 = bArr[i2 + 14];
            byte b16 = bArr[i2 + 15];
            byte b17 = bArr[i2 + 16];
            byte b18 = bArr[i2 + 17];
            byte b19 = bArr[i2 + 18];
            byte b20 = bArr[i2 + 19];
            byte b21 = bArr[i2 + 20];
            byte b22 = bArr[i2 + 21];
            byte b23 = bArr[i2 + 22];
            byte b24 = bArr[i2 + 23];
            st.z0(118, (b3 >> 3) & 1);
            st.z0(119, (b4 >> 3) & 1);
            st.z0(120, (b8 >> 3) & 1);
            st.z0(121, (b8 >> 2) & 1);
            st.z0(122, (b9 >> 4) & 1);
            st.z0(123, (b9 >> 6) & 1);
            st.z0(124, (b9 >> 7) & 1);
            st.z0(125, (b10 >> 7) & 1);
            st.z0(126, (b12 >> 3) & 1);
            st.z0(127, (b23 >> 3) & 1);
            st.z0(128, (b4 >> 7) & 1);
            st.z0(129, (b5 >> 7) & 1);
            st.z0(130, (b6 >> 3) & 1);
            st.z0(131, (b8 >> 7) & 1);
            st.z0(132, (b8 >> 1) & 1);
            st.z0(133, (b9 >> 5) & 1);
            st.z0(134, (b15 >> 3) & 1);
            st.z0(135, (b20 >> 3) & 1);
            st.z0(147, (b18 >> 7) & 1);
            int i8 = (b4 >> 5) & 1;
            int i9 = (b4 >> 2) & 1;
            int i10 = (b4 >> 1) & 1;
            int i11 = b4 & 1;
            int[] iArr2 = {i8, i8, i8, i8, 0, 0, 0, 0, i9, i9, i9, i9, (b4 >> 6) & 1, 0, i10, (b4 >> 4) & 1, i10, i11, i11};
            st.D0(136, iArr2, f12400l);
            f12400l = iArr2;
            int i12 = (b5 >> 6) & 1;
            int i13 = (b6 >> 5) & 1;
            int i14 = (b5 >> 1) & 1;
            int[] iArr3 = {i12, i12, i12, i12, (b5 >> 2) & 1, (b5 >> 4) & 1, (b6 >> 4) & 1, (b6 >> 6) & 1, (b6 >> 7) & 1, i13, i13, i13, (b5 >> 3) & 1, b5 & 1, i14, (b5 >> 5) & 1, i14, 0, 0};
            st.D0(137, iArr3, f12401m);
            f12401m = iArr3;
            int i15 = (b6 >> 2) & 1;
            int i16 = (b6 >> 1) & 1;
            int i17 = (b8 >> 6) & 1;
            int i18 = (b8 >> 5) & 1;
            int i19 = (b7 >> 1) & 1;
            int i20 = (b7 >> 2) & 1;
            int[] iArr4 = {i15, i15, i16, i16, 0, 0, 0, 0, i17, i17, i18, i18, (b7 >> 3) & 1, b6 & 1, i19, b7 & 1, i19, i20, i20};
            st.D0(138, iArr4, f12402n);
            f12402n = iArr4;
            int i21 = (b8 >> 4) & 1;
            int i22 = b8 & 1;
            int[] iArr5 = {i21, i21, i21, i21, 0, 0, 0, 0, 0, 0, 0, 0, i21, i21, i22, i22, i22, 0, 0};
            st.D0(139, iArr5, f12403o);
            f12403o = iArr5;
            int i23 = (b9 >> 2) & 1;
            int i24 = (b9 >> 1) & 1;
            int i25 = (b10 >> 6) & 1;
            int i26 = (b10 >> 4) & 1;
            int i27 = (b10 >> 5) & 1;
            int[] iArr6 = {i23, i23, i24, i24, 0, 0, 0, 0, i25, i25, i26, i26, (b9 >> 3) & 1, b9 & 1, i27, i27, i27, 0, 0};
            st.D0(140, iArr6, f12404p);
            f12404p = iArr6;
            int[] iArr7 = {(b10 >> 3) & 1, (b10 >> 2) & 1, (b10 >> 1) & 1, b10 & 1};
            st.D0(141, iArr7, f12405q);
            f12405q = iArr7;
            int[] iArr8 = {(b11 >> 7) & 1, (b11 >> 6) & 1, (b11 >> 5) & 1, (b11 >> 4) & 1, (b11 >> 2) & 1, b11 & 1, b12 & 1, (b12 >> 2) & 1, (b13 >> 7) & 1, (b13 >> 6) & 1, (b13 >> 5) & 1, (b13 >> 4) & 1, (b11 >> 3) & 1, (b12 >> 4) & 1, (b11 >> 1) & 1, (b12 >> 6) & 1, (b12 >> 1) & 1, (b12 >> 7) & 1, (b12 >> 5) & 1};
            st.D0(142, iArr8, f12406r);
            f12406r = iArr8;
            int[] iArr9 = {(b13 >> 3) & 1, (b13 >> 2) & 1, (b13 >> 1) & 1, b13 & 1, (b14 >> 2) & 1, b14 & 1, b15 & 1, (b15 >> 2) & 1, (b16 >> 7) & 1, (b16 >> 6) & 1, (b16 >> 5) & 1, (b16 >> 4) & 1, (b14 >> 3) & 1, (b15 >> 4) & 1, (b14 >> 1) & 1, (b15 >> 6) & 1, (b15 >> 1) & 1, (b15 >> 7) & 1, (b15 >> 5) & 1};
            st.D0(143, iArr9, f12407s);
            f12407s = iArr9;
            int[] iArr10 = {(b16 >> 3) & 1, (b16 >> 2) & 1, (b16 >> 1) & 1, b16 & 1, (b17 >> 6) & 1, (b17 >> 4) & 1, (b18 >> 4) & 1, (b18 >> 6) & 1, (b18 >> 3) & 1, (b18 >> 2) & 1, (b18 >> 1) & 1, b18 & 1, (b17 >> 7) & 1, b17 & 1, (b17 >> 5) & 1, (b17 >> 2) & 1, (b18 >> 5) & 1, (b17 >> 3) & 1, (b17 >> 1) & 1};
            st.D0(144, iArr10, f12408t);
            f12408t = iArr10;
            int[] iArr11 = {(b19 >> 7) & 1, (b19 >> 6) & 1, (b19 >> 5) & 1, (b19 >> 4) & 1, (b19 >> 2) & 1, b19 & 1, b20 & 1, (b20 >> 2) & 1, (b21 >> 3) & 1, (b21 >> 2) & 1, (b21 >> 1) & 1, b21 & 1, (b19 >> 3) & 1, (b20 >> 4) & 1, (b19 >> 1) & 1, (b20 >> 6) & 1, (b20 >> 1) & 1, (b20 >> 7) & 1, (b20 >> 5) & 1};
            st.D0(145, iArr11, f12409u);
            f12409u = iArr11;
            int[] iArr12 = {(b22 >> 7) & 1, (b22 >> 6) & 1, (b22 >> 5) & 1, (b22 >> 4) & 1, (b22 >> 2) & 1, b22 & 1, b23 & 1, (b23 >> 2) & 1, (b24 >> 7) & 1, (b24 >> 6) & 1, (b24 >> 5) & 1, (b24 >> 4) & 1, (b22 >> 3) & 1, (b23 >> 4) & 1, (b22 >> 1) & 1, (b23 >> 6) & 1, (b23 >> 1) & 1, (b23 >> 7) & 1, (b23 >> 5) & 1};
            st.D0(146, iArr12, f12410v);
            f12410v = iArr12;
            return;
        }
        if (b2 == -24) {
            st.z0(Process.MEDIA_UID, (bArr[i2 + 3] & 255) - 1);
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 49) {
            byte b25 = bArr[i2 + 2];
            byte b26 = bArr[i2 + 3];
            byte b27 = bArr[i2 + 4];
            st.z0(10, (b25 >> 6) & 1);
            st.z0(13, (b25 >> 3) & 1);
            st.z0(62, (b25 >> 2) & 1);
            st.z0(11, (b25 >> 0) & 1);
            int[] iArr13 = new int[1];
            iArr13[0] = ((b26 >> 4) & 1) == 0 ? 0 : 1;
            st.z0(12, iArr13);
            st.z0(16, (b27 >> 5) & 1);
            st.z0(65, (b27 >> 4) & 1);
            byte b28 = bArr[i2 + 6];
            if (b28 == 3) {
                i4 = 1;
                i5 = 0;
                i6 = 0;
            } else if (b28 == 4) {
                i5 = 1;
                i4 = 1;
                i6 = 0;
            } else if (b28 == 5) {
                i6 = 1;
                i4 = 1;
                i5 = 0;
            } else if (b28 == 6) {
                i6 = 1;
                i5 = 0;
                i4 = 0;
            } else if (b28 != 7) {
                i5 = b28 != 10 ? 0 : 1;
                i6 = i5;
                i4 = i6;
            } else {
                i5 = 1;
                i6 = 1;
                i4 = 0;
            }
            st.z0(18, i5);
            st.z0(19, i6);
            st.z0(20, i4);
            int i28 = bArr[i2 + 7] & 255;
            st.z0(21, i28 <= 7 ? i28 : 7);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                int i29 = i2 + 9;
                byte b29 = bArr[i29];
                if (b29 == -2) {
                    st.z0(27, -2);
                } else if (b29 != -1) {
                    st.z0(27, (bArr[i29] & 255) * 5);
                } else {
                    st.z0(27, -3);
                }
                int i30 = i2 + 8;
                byte b30 = bArr[i30];
                if (b30 == -2) {
                    st.z0(28, -2);
                    return;
                } else if (b30 != -1) {
                    st.z0(28, (bArr[i30] & 255) * 5);
                    return;
                } else {
                    st.z0(28, -3);
                    return;
                }
            }
            int i31 = i2 + 8;
            byte b31 = bArr[i31];
            if (b31 == -2) {
                st.z0(27, -2);
            } else if (b31 != -1) {
                st.z0(27, (bArr[i31] & 255) * 5);
            } else {
                st.z0(27, -3);
            }
            int i32 = i2 + 9;
            byte b32 = bArr[i32];
            if (b32 == -2) {
                st.z0(28, -2);
                return;
            } else if (b32 != -1) {
                st.z0(28, (bArr[i32] & 255) * 5);
                return;
            } else {
                st.z0(28, -3);
                return;
            }
        }
        if (b2 == 65) {
            if (pt.a()) {
                u0.d.R2(a3(bArr[i2 + 2] & 255));
                u0.d.S2(a3(bArr[i2 + 3] & 255));
                u0.d.T2(a3(bArr[i2 + 4] & 255));
                u0.d.U2(a3(bArr[i2 + 5] & 255));
                u0.d.D2(a3(bArr[i2 + 6] & 255));
                u0.d.E2(a3(bArr[i2 + 7] & 255));
                u0.d.F2(a3(bArr[i2 + 8] & 255));
                u0.d.G2(a3(bArr[i2 + 9] & 255));
                return;
            }
            return;
        }
        if (b2 != 17) {
            if (b2 == 18) {
                byte b33 = bArr[i2 + 4];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b33 >> 6) & 1);
                    st.z0(2, (b33 >> 7) & 1);
                } else {
                    st.z0(1, (b33 >> 7) & 1);
                    st.z0(2, (b33 >> 6) & 1);
                }
                st.z0(3, (b33 >> 5) & 1);
                st.z0(4, (b33 >> 4) & 1);
                st.z0(5, (b33 >> 3) & 1);
                st.z0(0, (b33 >> 2) & 1);
                return;
            }
            if (b2 != 22) {
                if (b2 != 23) {
                    return;
                }
                st.z0(110, ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255));
                st.z0(111, ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255));
                st.z0(112, ((bArr[i2 + 7] & 255) << 16) | ((bArr[i2 + 8] & 255) << 8) | (bArr[i2 + 9] & 255));
                st.z0(113, ((bArr[i2 + 10] & 255) << 8) | (bArr[i2 + 11] & 255));
                st.z0(114, ((bArr[i2 + 12] & 255) << 16) | ((bArr[i2 + 13] & 255) << 8) | (bArr[i2 + 14] & 255));
                st.z0(115, (bArr[i2 + 16] & 255) | ((bArr[i2 + 15] & 255) << 8));
                return;
            }
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 4] & 255));
            st.z0(100, ((bArr[i2 + 5] & 255) << 8) | (bArr[i2 + 6] & 255));
            st.z0(101, ((bArr[i2 + 7] & 255) << 8) | (bArr[i2 + 8] & 255));
            st.z0(102, ((bArr[i2 + 9] & 255) << 16) | ((bArr[i2 + 10] & 255) << 8) | (bArr[i2 + 11] & 255));
            st.z0(103, ((bArr[i2 + 12] & 255) << 8) | (bArr[i2 + 13] & 255));
            byte b34 = bArr[i2 + 14];
            st.z0(104, b34 & 3 & 255);
            st.z0(105, (b34 >> 2) & 3 & 255);
            st.z0(106, (b34 >> 4) & 3 & 255);
            st.z0(107, (b34 >> 6) & 1 & 255);
            st.z0(108, (b34 >> 7) & 1 & 255);
            int i33 = bArr[i2 + 15] & 255;
            if (i33 < 0) {
                i7 = 0;
            } else if (i33 <= 10) {
                i7 = i33;
            }
            st.z0(109, this.f12412b[i7]);
            return;
        }
        int i34 = i2 + 4;
        byte b35 = bArr[i34];
        int i35 = i2 + 5;
        byte b36 = bArr[i35];
        if (b35 == 12 && b36 == 1) {
            if (o1.u.Y0().equals("com.syu.canbus")) {
                o1.u.k();
            } else {
                o1.u.v();
            }
        }
        if (pt.a()) {
            byte b37 = bArr[i34];
            byte b38 = bArr[i35];
            this.f12414d = b37 & 255;
            int i36 = 0;
            while (true) {
                iArr = this.f12416f;
                if (i36 >= iArr.length) {
                    break;
                }
                int i37 = this.f12414d;
                if (i37 == iArr[i36][0]) {
                    if (i37 == 0) {
                        break;
                    }
                    this.f12413c = i36;
                    break;
                }
                i36++;
            }
            if ((b38 & 255) == 0) {
                int i38 = this.f12413c;
                if (i38 < iArr.length && i38 != 255) {
                    l0.b0.l0(iArr[i38][1], 1);
                }
                this.f12413c = 255;
            } else if (i36 < iArr.length) {
                int i39 = h0.c.E;
                if ((i39 == 4 || i39 == 3 || i39 == 5) && iArr[i36][0] == 6) {
                    l0.b0.l0(26, 0);
                } else {
                    l0.b0.l0(iArr[i36][1], 0);
                }
            }
            st.l(bArr[i2 + 9], bArr[i2 + 8], true, 5000);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f12417g.j();
        st.r0(this.f12421k);
        o1.y yVar = u0.c.f17381m;
        yVar.d(this.f12419i);
        st.r0(l0.h0.f13104f);
        w0.e.f17810a.d(l0.h0.f13104f);
        w0.e.f17814e.d(l0.h0.f13104f);
        yVar.d(this.f12420j);
        u0.c.f17369a.d(this.f12420j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 149) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 101) {
            if (iArr == null || iArr.length <= 0 || iArr[0] != 3) {
                return;
            }
            z.k.s(227, 2, -14, 6, -1);
            return;
        }
        if (i2 == 1005 && iArr != null && iArr.length > 0) {
            iArr[0] = iArr[0] + 1;
            if (iArr[0] < 1) {
                iArr[0] = 1;
            } else if (iArr[0] > 3) {
                iArr[0] = 3;
            }
            b3(iArr[0]);
        }
    }

    public final void b3(int i2) {
        f12411w = i2;
        z.k.s(227, 2, -14, (byte) i2, -1);
        int iB = this.f12417g.b(1, 0);
        int i3 = f12411w;
        if (iB != i3) {
            this.f12417g.g(1, i3);
        }
    }
}
