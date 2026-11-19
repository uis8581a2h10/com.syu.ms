package k0;

import android.drm.DrmManagerClient;
import android.os.Process;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class fm extends nt {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f5355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f5356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f5357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f5358v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f5359w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f5360x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5361b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5364e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5362c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5363d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{6, 13}, new int[]{7, 6}, new int[]{8, 12}, new int[]{9, 18}, new int[]{10, 26}, new int[]{13, 29}, new int[]{19, 31}, new int[]{20, 30}, new int[]{21, 29}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5365f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f5366g = {new int[]{1, 21}, new int[]{2, 54}, new int[]{3, 18}, new int[]{4, 1}, new int[]{6, 3}, new int[]{7, 4}, new int[]{8, 5}, new int[]{9, 6}, new int[]{10, 0}, new int[]{11, 38}, new int[]{12, 1}, new int[]{13, 55}, new int[]{14, 8}, new int[]{15, 7}, new int[]{16, 30}, new int[]{17, 31}, new int[]{18, 29}, new int[]{19, 34}, new int[]{20, 35}, new int[]{21, 1}, new int[]{22, 11}, new int[]{48, 49}, new int[]{49, 40}, new int[]{50, 41}, new int[]{51, 42}, new int[]{52, 43}, new int[]{53, 44}, new int[]{54, 45}, new int[]{55, 46}, new int[]{56, 47}, new int[]{57, 48}, new int[]{58, 50}, new int[]{59, 51}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public o1.g0 f5367h = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5368i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5369j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5370k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5371l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f5372m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5373n = 6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f5374o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5375p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f5376q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f5377r = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 198, 6, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, (byte) (!DateFormat.is24HourFormat(App.c()) ? 1 : 0));
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(fm.this.f5377r);
            fm.this.f5375p = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fm fmVar = fm.this;
            int i2 = fmVar.f5375p - 1;
            fmVar.f5375p = i2;
            if (i2 <= 0) {
                l0.b0.p0(fmVar.f5377r);
                fm.this.f5375p = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (App.c().getResources().getConfiguration().orientation == 1) {
                z.k.s(227, 198, 3, 41, 1, 0);
            } else {
                z.k.s(227, 198, 3, 41, 0, 0);
            }
            int i3 = pt.f9195c;
            if (i3 == 122) {
                z.k.s(227, 198, 3, 43, 1, 0);
            } else if (i3 == 208) {
                z.k.s(227, 198, 3, 43, 0, 0);
            } else if (i3 == 252) {
                z.k.s(227, 198, 3, 43, 2, 0);
            }
            fm fmVar2 = fm.this;
            fmVar2.m3(fmVar2.f5367h.b(1, 0));
            fm fmVar3 = fm.this;
            fmVar3.h3(fmVar3.f5367h.b(2, 0));
            fm fmVar4 = fm.this;
            fmVar4.i3(fmVar4.f5367h.b(3, 0));
            fm fmVar5 = fm.this;
            fmVar5.j3(fmVar5.f5367h.b(4, 0));
            fm fmVar6 = fm.this;
            fmVar6.k3(fmVar6.f5367h.b(5, 0));
            fm fmVar7 = fm.this;
            fmVar7.l3(fmVar7.f5367h.b(6, 0));
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f5367h.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8835l = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 1;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        }
        u0.c.f17381m.a(this.f5376q, 1);
        st.A(this.f5374o);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        byte b2 = bArr[i2];
        if (b2 == 37) {
            int i4 = i2 + 2;
            st.z0(10, (bArr[i4] >> 7) & 1);
            st.z0(11, (bArr[i4] >> 6) & 1);
            st.z0(12, (bArr[i4] >> 5) & 1);
            st.z0(13, (bArr[i4] >> 3) & 1);
            st.z0(14, (bArr[i4] >> 2) & 1);
            int i5 = i2 + 3;
            st.z0(18, (bArr[i5] >> 7) & 1);
            st.z0(19, (bArr[i5] >> 6) & 1);
            st.z0(20, (bArr[i5] >> 5) & 1);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                int i6 = i2 + 4;
                if ((bArr[i6] & 255) == 0) {
                    st.z0(28, -2);
                } else if ((bArr[i6] & 255) == 255) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, bArr[i6] & 255);
                }
                int i7 = i2 + 5;
                if ((bArr[i7] & 255) == 0) {
                    st.z0(27, -2);
                } else if ((bArr[i7] & 255) == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, bArr[i7] & 255);
                }
            } else {
                int i8 = i2 + 4;
                if ((bArr[i8] & 255) == 0) {
                    st.z0(27, -2);
                } else if ((bArr[i8] & 255) == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, bArr[i8] & 255);
                }
                int i9 = i2 + 5;
                if ((bArr[i9] & 255) == 0) {
                    st.z0(28, -2);
                } else if ((bArr[i9] & 255) == 255) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, bArr[i9] & 255);
                }
            }
            int i10 = i2 + 6;
            st.z0(65, (bArr[i10] >> 7) & 1);
            st.z0(16, (bArr[i10] >> 6) & 1);
            st.z0(15, (bArr[i10] >> 5) & 1);
            st.z0(37, (bArr[i10] >> 0) & 1);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                int i11 = i2 + 7;
                st.z0(30, (bArr[i11] >> 4) & 15);
                st.z0(29, (bArr[i11] >> 0) & 15);
            } else {
                int i12 = i2 + 7;
                st.z0(29, (bArr[i12] >> 4) & 15);
                st.z0(30, (bArr[i12] >> 0) & 15);
            }
            st.z0(21, bArr[i2 + 8] & 255);
        }
        if (b2 == 48) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, 540);
            return;
        }
        if (b2 == 40) {
            byte b3 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b3 >> 7) & 1);
                st.z0(2, (b3 >> 6) & 1);
            } else {
                st.z0(1, (b3 >> 6) & 1);
                st.z0(2, (b3 >> 7) & 1);
            }
            st.z0(3, (b3 >> 4) & 1);
            st.z0(4, (b3 >> 5) & 1);
            st.z0(5, (b3 >> 3) & 1);
            st.z0(0, (b3 >> 2) & 1);
            return;
        }
        if (b2 == 41) {
            byte b4 = bArr[i2 + 2];
            byte b5 = bArr[i2 + 3];
            this.f5365f = b4 & 255;
            int i13 = 0;
            while (true) {
                iArr = this.f5366g;
                if (i13 >= iArr.length) {
                    break;
                }
                int i14 = this.f5365f;
                if (i14 == iArr[i13][0]) {
                    if (i14 == 0) {
                        break;
                    }
                    this.f5364e = i13;
                    break;
                }
                i13++;
            }
            switch (this.f5365f) {
                case 14:
                    for (int i15 = 0; i15 < (b5 & 255); i15++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 15:
                    for (int i16 = 0; i16 < (b5 & 255); i16++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 16:
                    for (int i17 = 0; i17 < (b5 & 255); i17++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                case 17:
                    for (int i18 = 0; i18 < (b5 & 255); i18++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                default:
                    int i19 = b5 & 255;
                    if (i19 == 1) {
                        if (i13 < iArr.length) {
                            l0.b0.l0(iArr[i13][1], 0);
                        }
                    } else if (i19 == 0) {
                        int i20 = this.f5364e;
                        if (i20 < iArr.length && i20 != 255) {
                            l0.b0.l0(iArr[i20][1], 1);
                        }
                        this.f5364e = 255;
                    }
                    break;
            }
        }
        if (b2 == 56) {
            st.z0(98, bArr[i2 + 2] & 255);
            st.z0(99, bArr[i2 + 3] & 255);
            st.z0(100, bArr[i2 + 4] & 255);
            st.z0(101, bArr[i2 + 5] & 255);
            st.z0(102, bArr[i2 + 6] & 255);
            st.z0(103, bArr[i2 + 7] & 255);
            st.z0(104, bArr[i2 + 8] & 255);
            st.z0(105, bArr[i2 + 9] & 255);
            st.z0(106, bArr[i2 + 10] & 255);
            st.z0(107, bArr[i2 + 11] & 255);
            st.z0(108, bArr[i2 + 12] & 255);
            st.z0(109, bArr[i2 + 13] & 255);
            st.z0(110, bArr[i2 + 14] & 255);
            st.z0(111, bArr[i2 + 15] & 255);
            st.z0(112, bArr[i2 + 16] & 255);
            st.z0(113, bArr[i2 + 17] & 255);
            st.z0(114, bArr[i2 + 18] & 255);
            st.z0(115, bArr[i2 + 19] & 255);
            st.z0(116, bArr[i2 + 20] & 255);
            st.z0(117, bArr[i2 + 21] & 255);
            st.z0(118, bArr[i2 + 22] & 255);
            int i21 = i2 + 23;
            st.z0(119, (bArr[i21] >> 6) & 3);
            st.z0(120, (bArr[i21] >> 5) & 1);
            st.z0(121, (bArr[i21] >> 4) & 1);
            st.z0(122, (bArr[i21] >> 3) & 1);
            st.z0(123, (bArr[i21] >> 1) & 3);
            st.z0(124, (bArr[i21] >> 0) & 1);
            int i22 = i2 + 24;
            st.z0(125, (bArr[i22] >> 7) & 1);
            st.z0(126, (bArr[i22] >> 5) & 3);
            st.z0(127, (bArr[i22] >> 4) & 1);
            st.z0(128, (bArr[i22] >> 3) & 1);
            st.z0(129, (bArr[i22] >> 2) & 1);
            st.z0(130, (bArr[i22] >> 1) & 1);
            st.z0(131, (bArr[i22] >> 0) & 1);
            int i23 = i2 + 25;
            st.z0(132, (bArr[i23] >> 6) & 3);
            st.z0(133, (bArr[i23] >> 5) & 1);
            st.z0(134, (bArr[i23] >> 4) & 1);
            st.z0(135, (bArr[i23] >> 3) & 1);
            st.z0(136, (bArr[i23] >> 2) & 1);
            st.z0(Process.MEDIA_UID, (bArr[i23] >> 2) & 1);
            st.z0(137, (bArr[i23] >> 1) & 1);
            if (((bArr[i23] >> 0) & 1) == 1) {
                st.a(1);
            } else {
                st.a(0);
            }
            int i24 = i2 + 26;
            st.z0(141, (bArr[i24] >> 7) & 1);
            st.z0(142, (bArr[i24] >> 6) & 1);
            st.z0(143, (bArr[i24] >> 5) & 1);
            st.z0(144, (bArr[i24] >> 4) & 1);
            st.z0(145, (bArr[i24] >> 3) & 1);
            st.z0(146, (bArr[i24] >> 2) & 1);
            st.z0(147, (bArr[i24] >> 1) & 1);
            st.z0(148, (bArr[i24] >> 0) & 1);
            st.z0(149, (bArr[i2 + 27] >> 7) & 1);
            return;
        }
        if (b2 == 57) {
            int i25 = i2 + 2;
            if (bArr[i25] == 0) {
                st.z0(151, bArr[i2 + 3] & 255);
                return;
            } else if (bArr[i25] == 1) {
                st.z0(152, bArr[i2 + 3] & 255);
                return;
            } else {
                if (bArr[i25] == 2) {
                    st.z0(153, bArr[i2 + 3] & 255);
                    return;
                }
                return;
            }
        }
        switch (b2) {
            case 33:
                byte b6 = bArr[i2 + 2];
                byte b7 = bArr[i2 + 3];
                this.f5362c = b6 & 255;
                int i26 = 0;
                while (true) {
                    iArr2 = this.f5363d;
                    if (i26 < iArr2.length) {
                        int i27 = this.f5362c;
                        if (i27 != iArr2[i26][0]) {
                            i26++;
                        } else if (i27 != 0) {
                            this.f5361b = i26;
                        }
                    }
                }
                int i28 = this.f5362c;
                if (i28 == 19) {
                    for (int i29 = 0; i29 < (b7 & 255); i29++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                } else if (i28 != 20) {
                    int i30 = b7 & 255;
                    if (i30 == 1) {
                        if (i26 < iArr2.length) {
                            l0.b0.l0(iArr2[i26][1], 0);
                        }
                    } else if (i30 == 0) {
                        int i31 = this.f5361b;
                        if (i31 < iArr2.length && i31 != 255) {
                            l0.b0.l0(iArr2[i31][1], 1);
                        }
                        this.f5361b = 255;
                    }
                } else {
                    for (int i32 = 0; i32 < (b7 & 255); i32++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                }
                break;
            case 34:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i33 = i2 + 2;
                int i34 = bArr[i33] & 255;
                int i35 = i2 + 3;
                int i36 = bArr[i35] & 255;
                int i37 = i2 + 4;
                int i38 = bArr[i37] & 255;
                int i39 = i2 + 5;
                int i40 = bArr[i39] & 255;
                if (i34 == 0 && i36 == 0 && i38 == 0 && i40 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i34 || l0.c0.f13058h != i36 || l0.c0.f13059i != i38 || l0.c0.f13060j != i40) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i34;
                l0.c0.f13058h = i36;
                l0.c0.f13059i = i38;
                l0.c0.f13060j = i40;
                u0.d.D2(l0.c0.E0(bArr[i33] & 255));
                u0.d.E2(l0.c0.E0(bArr[i35] & 255));
                u0.d.F2(l0.c0.E0(bArr[i37] & 255));
                u0.d.G2(l0.c0.E0(bArr[i39] & 255));
                break;
            default:
                switch (b2) {
                    case 125:
                        st.z0(138, (bArr[i2 + 3] >> 0) & 15);
                        break;
                    case 126:
                        st.z0(139, ((bArr[i2 + 5] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                        st.z0(140, (bArr[i2 + 11] & 255) | ((bArr[i2 + 10] << 8) & 65280));
                        break;
                    case 127:
                        st.M(new String(bArr, i2 + 2, i3 - 2));
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f5367h.j();
        u0.c.f17381m.d(this.f5376q);
        l0.b0.p0(this.f5377r);
        st.r0(this.f5374o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 159) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            switch (iArr[0]) {
                case 54:
                    m3(iArr[1]);
                    break;
                case 55:
                default:
                    z.k.s(227, 198, 3, iArr[0], iArr[1], iArr[2]);
                    break;
                case 56:
                    h3(iArr[1]);
                    break;
                case 57:
                    if (iArr[1] == 1) {
                        i3(iArr[2]);
                    } else {
                        j3(iArr[2]);
                    }
                    if (iArr[2] != 0) {
                        z.k.s(227, 198, 3, iArr[0], iArr[1], iArr[2]);
                    }
                    break;
                case 58:
                    if (iArr[1] == 1) {
                        k3(iArr[2]);
                    } else {
                        l3(iArr[2]);
                    }
                    if (iArr[2] != 0) {
                        z.k.s(227, 198, 3, iArr[0], iArr[1], iArr[2]);
                    }
                    break;
            }
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 130, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 2) {
            z.k.s(227, 134, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, 199, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1005 && iArr != null && iArr.length > 0) {
            int i3 = iArr[0];
            if (i3 != 16) {
                if (i3 != 17) {
                    return;
                }
                z.k.s(227, 198, 2, 47, 0);
            } else {
                z.k.s(227, 199, 2, 38, 1);
                a.i.a0(100L);
                z.k.s(227, 199, 2, 38, 0);
            }
        }
    }

    public final void h3(int i2) {
        f5356t = i2;
        z.k.s(227, 198, 3, 56, i2, 0);
        st.z0(154, i2);
        int iB = this.f5367h.b(2, 0);
        int i3 = f5356t;
        if (iB != i3) {
            this.f5367h.g(2, i3);
        }
    }

    public final void i3(int i2) {
        f5357u = i2;
        st.z0(155, i2);
        int iB = this.f5367h.b(3, 0);
        int i3 = f5357u;
        if (iB != i3) {
            this.f5367h.g(3, i3);
        }
    }

    public final void j3(int i2) {
        f5358v = i2;
        st.z0(156, i2);
        int iB = this.f5367h.b(4, 0);
        int i3 = f5358v;
        if (iB != i3) {
            this.f5367h.g(4, i3);
        }
    }

    public final void k3(int i2) {
        f5359w = i2;
        st.z0(157, i2);
        int iB = this.f5367h.b(5, 0);
        int i3 = f5359w;
        if (iB != i3) {
            this.f5367h.g(5, i3);
        }
    }

    public final void l3(int i2) {
        f5360x = i2;
        st.z0(158, i2);
        int iB = this.f5367h.b(6, 0);
        int i3 = f5360x;
        if (iB != i3) {
            this.f5367h.g(6, i3);
        }
    }

    public final void m3(int i2) {
        f5355s = i2;
        z.k.s(227, 198, 3, 54, i2, 0);
        st.z0(150, i2);
        int iB = this.f5367h.b(1, 0);
        int i3 = f5355s;
        if (iB != i3) {
            this.f5367h.g(1, i3);
        }
    }
}
