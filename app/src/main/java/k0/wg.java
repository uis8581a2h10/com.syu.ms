package k0;

import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.opengl.GLES10;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class wg extends nt {
    public static int A = 7;
    public static int B = 7;
    public static int C = 7;
    public static int D = 7;
    public static int E = 7;
    public static int F = 0;
    public static int G = 3;
    public static int H = 1;
    public static int I = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f11710x = 255;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f11711y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f11712z = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11714c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11715d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 18}, new int[]{7, 13}, new int[]{8, 26}, new int[]{9, 0}, new int[]{10, 1}, new int[]{11, 6}, new int[]{12, 21}, new int[]{13, 12}, new int[]{14, 7}, new int[]{15, 8}, new int[]{16, 30}, new int[]{17, 31}, new int[]{18, 80}, new int[]{19, 81}, new int[]{20, 82}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f11716e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f11717f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f11718g = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11719h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11720i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f11721j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11722k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11723l = 5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f11724m = 6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f11725n = 7;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f11726o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f11727p = 9;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f11728q = 10;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f11729r = 11;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public o1.g0 f11730s = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f11731t = new d();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f11732u = 5;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Runnable f11733v = new e();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f11734w = new f();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = wg.f11710x;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 == 13 && wg.f11710x != 13) {
                    z.k.s(227, 192, 5, 12, 0, 0, 0, 0);
                }
                wg.f11710x = u0.b.D;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            z.k.s(227, 198, 6, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wg.a3();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                z.k.s(227, 144, 2, 41, 0);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(wg.this.f11734w);
            wg.this.f11732u = (byte) 5;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            wg wgVar = wg.this;
            wgVar.f11732u = (byte) (wgVar.f11732u - 1);
            if (u0.b.f17301a0 == 1) {
                wgVar.g3(wgVar.f11730s.b(1, 0));
                wg wgVar2 = wg.this;
                wgVar2.b3(wgVar2.f11730s.b(2, 16), wg.this.f11730s.b(3, 7), wg.this.f11730s.b(4, 7), wg.this.f11730s.b(5, 7), wg.this.f11730s.b(6, 7), wg.this.f11730s.b(7, 7), wg.this.f11730s.b(8, 0), wg.this.f11730s.b(9, 3), wg.this.f11730s.b(10, 1), wg.this.f11730s.b(11, 1));
                switch (pt.f9191a) {
                    case 1442244:
                    case 7602631:
                        z.k.s(227, 198, 2, 19, 1);
                        break;
                    case 7537095:
                    case 9241015:
                        z.k.s(227, 198, 2, 19, 0);
                        break;
                }
            }
            wg wgVar3 = wg.this;
            if (wgVar3.f11732u > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(wgVar3.f11734w);
                wg.this.f11732u = (byte) 5;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a  */
    public static void a3() {
        int[] iArr = new int[7];
        int i2 = 0;
        for (int i3 = 0; i3 < 7; i3++) {
            iArr[i3] = 0;
        }
        iArr[0] = 192;
        iArr[1] = 5;
        int i4 = u0.b.D;
        if (i4 == 1) {
            iArr[2] = 1;
            int i5 = w0.d.f17791h;
            if (i5 == 65536 || i5 == 65537 || i5 == 65538) {
                iArr[3] = 0;
            } else if (i5 == 0 || i5 == 1) {
                iArr[3] = 16;
            }
            int i6 = w0.d.f17792i;
            iArr[4] = (i6 >> 8) & 255;
            iArr[5] = i6 & 255;
        } else if (i4 == 4) {
            iArr[2] = 2;
            iArr[3] = o0.e.C;
        } else if (i4 == 10) {
            iArr[2] = 8;
            iArr[3] = u0.b.u3;
        } else if (i4 == 13) {
            iArr[2] = 12;
        } else if (i4 == 7) {
            iArr[2] = 2;
            iArr[3] = o0.e.C;
        } else if (i4 != 8) {
            iArr[2] = 7;
        } else {
            iArr[2] = 8;
            iArr[3] = u0.b.u3;
        }
        int[] iArr2 = new int[8];
        iArr2[0] = 227;
        while (i2 < 7) {
            int i7 = i2 + 1;
            iArr2[i7] = iArr[i2];
            i2 = i7;
        }
        z.k.s(iArr2);
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f11730s.a();
        u0.c.f17381m.a(this.f11733v, 1);
        u0.c.f17369a.a(this.f11716e, 1);
        st.A(this.f11717f);
        st.A(this.f11718g);
        this.f11732u = (byte) 5;
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8835l = 0;
        otVar.f8838o = 0;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        } else {
            this.f8513a.f8832i = 1;
        }
        l0.b0.a(this.f11731t);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 32) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f11714c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f11715d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f11714c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f11713b = i7;
                    break;
                }
                i7++;
            }
            switch (this.f11714c) {
                case 14:
                    for (int i9 = 0; i9 < (b4 & 255); i9++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    break;
                case 15:
                    for (int i10 = 0; i10 < (b4 & 255); i10++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    break;
                case 16:
                    for (int i11 = 0; i11 < (b4 & 255); i11++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                    break;
                case 17:
                    for (int i12 = 0; i12 < (b4 & 255); i12++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                    break;
                case 18:
                    for (int i13 = 0; i13 < (b4 & 255); i13++) {
                        l0.b0.l0(81, 0);
                    }
                    l0.b0.l0(81, 1);
                    break;
                case 19:
                    for (int i14 = 0; i14 < (b4 & 255); i14++) {
                        l0.b0.l0(80, 0);
                    }
                    l0.b0.l0(80, 1);
                    break;
                default:
                    int i15 = b4 & 255;
                    if (i15 == 1) {
                        if (i7 < iArr.length) {
                            l0.b0.l0(iArr[i7][1], 0);
                        }
                    } else if (i15 == 0) {
                        int i16 = this.f11713b;
                        if (i16 < iArr.length) {
                            i4 = 255;
                            if (i16 != 255) {
                                l0.b0.l0(iArr[i16][1], 1);
                            }
                        } else {
                            i4 = 255;
                        }
                        this.f11713b = i4;
                    }
                    break;
            }
        }
        if (b2 == 39) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            int i17 = i2 + 4;
            byte b7 = bArr[i17];
            int i18 = i2 + 5;
            byte b8 = bArr[i18];
            byte b9 = bArr[i2 + 6];
            st.z0(10, (b5 >> 7) & 1);
            st.z0(11, (b5 >> 6) & 1);
            st.z0(12, (b5 >> 5) & 1);
            st.z0(13, (b5 >> 4) & 1);
            st.z0(26, (b5 >> 3) & 1);
            st.z0(14, (b5 >> 2) & 1);
            st.z0(65, (b5 >> 1) & 1);
            st.z0(16, (b5 >> 0) & 1);
            st.z0(18, (b6 >> 7) & 1);
            st.z0(19, (b6 >> 6) & 1);
            int i19 = b6 >> 5;
            st.z0(20, i19 & 1);
            st.z0(77, i19 & 7);
            st.z0(21, b6 & DhcpPacket.DHCP_DOMAIN_NAME);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                i6 = b7;
                i5 = b8;
                i6 = bArr[i18] & 255;
                i5 = bArr[i17] & 255;
            }
            i6 = b7;
            i5 = b8;
            int i20 = i6 & 255;
            if (i6 == 0) {
                st.z0(27, -2);
            } else if (i6 == -1) {
                st.z0(27, -3);
            } else {
                st.z0(27, i20);
            }
            int i21 = i5 & 255;
            if (i5 == 0) {
                st.z0(28, -2);
            } else if (i5 == -1) {
                st.z0(28, -3);
            } else {
                st.z0(28, i21);
            }
            st.z0(22, (b9 >> 7) & 1);
            st.z0(23, (b9 >> 6) & 1);
            st.z0(24, (b9 >> 5) & 1);
            st.z0(67, (b9 >> 3) & 1);
            st.z0(54, (b9 >> 2) & 1);
            st.z0(52, (b9 >> 1) & 1);
            st.z0(37, (b9 >> 0) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 10880);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            this.f11732u = (byte) 0;
            return;
        }
        if (b2 == 53) {
            if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                int i22 = i2 + 2;
                l0.c0.b((bArr[i22] >> 5) & 1, (bArr[i22] >> 4) & 1, 0);
            } else {
                int i23 = i2 + 2;
                l0.c0.a((bArr[i23] >> 5) & 1, (bArr[i23] >> 4) & 1, 0);
            }
            st.z0(116, bArr[i2 + 2] & 255);
            st.z0(117, bArr[i2 + 3] & 255);
            st.z0(118, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(119, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(120, ((bArr[i2 + 9] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
            st.z0(121, bArr[i2 + 12] & 255);
            int i24 = i2 + 13;
            st.z0(122, (bArr[i24] >> 7) & 1);
            st.z0(123, (bArr[i24] >> 6) & 1);
            l0.h0.u(bArr[i2 + 8] & 255);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.t1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.t1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.t1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.t1(bArr[i2 + 5] & 255));
                break;
            case 35:
                u0.d.D2(l0.c0.t1(bArr[i2 + 2] & 255));
                u0.d.E2(l0.c0.t1(bArr[i2 + 3] & 255));
                u0.d.F2(l0.c0.t1(bArr[i2 + 4] & 255));
                u0.d.G2(l0.c0.t1(bArr[i2 + 5] & 255));
                break;
            case 36:
                int i25 = i2 + 2;
                int i26 = bArr[i25] & 255;
                if ((bArr[i25] & 1) == 1) {
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(2, (i26 >> 6) & 1);
                        st.z0(1, (i26 >> 7) & 1);
                    } else {
                        st.z0(2, (i26 >> 7) & 1);
                        st.z0(1, (i26 >> 6) & 1);
                    }
                    st.z0(4, (i26 >> 5) & 1);
                    st.z0(3, (i26 >> 4) & 1);
                    st.z0(5, (i26 >> 3) & 1);
                    st.z0(0, (i26 >> 2) & 1);
                }
                break;
            default:
                switch (b2) {
                    case 55:
                        int i27 = i2 + 2;
                        st.z0(99, (bArr[i27] >> 4) & 1);
                        st.z0(100, (bArr[i27] >> 0) & 15);
                        break;
                    case 56:
                        int i28 = i2 + 2;
                        st.z0(101, (bArr[i28] >> 0) & 1);
                        st.z0(102, (bArr[i28] >> 1) & 3);
                        st.z0(103, (bArr[i28] >> 3) & 3);
                        st.z0(104, (bArr[i28] >> 5) & 3);
                        st.z0(105, (bArr[i28] >> 7) & 1);
                        int i29 = (bArr[i28] >> 1) & 3;
                        int i30 = i2 + 3;
                        byte b10 = bArr[i30];
                        int i31 = i2 + 4;
                        byte b11 = bArr[i31];
                        int i32 = i2 + 5;
                        byte b12 = bArr[i32];
                        int i33 = i2 + 6;
                        byte b13 = bArr[i33];
                        if (i29 == 0) {
                            o1.x[] xVarArr = pt.f9201f;
                            o1.x.C(xVarArr, 1049, new int[]{8, b10 | 256}, null, null);
                            o1.x.C(xVarArr, 1049, new int[]{8, b11 | 512}, null, null);
                            o1.x.C(xVarArr, 1049, new int[]{8, b12 | 768}, null, null);
                            o1.x.C(xVarArr, 1049, new int[]{8, b13 | 1024}, null, null);
                        } else if (i29 != 1) {
                            o1.x[] xVarArr2 = pt.f9201f;
                            o1.x.C(xVarArr2, 1049, new int[]{8, (b10 * 4) | GLES10.GL_MODULATE}, null, null);
                            o1.x.C(xVarArr2, 1049, new int[]{8, (b11 * 4) | GLES10.GL_TEXTURE_ENV_MODE}, null, null);
                            o1.x.C(xVarArr2, 1049, new int[]{8, (b12 * 4) | GLES10.GL_TEXTURE_ENV}, null, null);
                            o1.x.C(xVarArr2, 1049, new int[]{8, (b13 * 4) | 9216}, null, null);
                        } else {
                            o1.x[] xVarArr3 = pt.f9201f;
                            o1.x.C(xVarArr3, 1049, new int[]{8, b10 | 4352}, null, null);
                            o1.x.C(xVarArr3, 1049, new int[]{8, b11 | 4608}, null, null);
                            o1.x.C(xVarArr3, 1049, new int[]{8, b12 | 4864}, null, null);
                            o1.x.C(xVarArr3, 1049, new int[]{8, b13 | 5120}, null, null);
                        }
                        st.z0(106, bArr[i30] & 255);
                        st.z0(107, bArr[i31] & 255);
                        st.z0(108, bArr[i32] & 255);
                        st.z0(109, bArr[i33] & 255);
                        int i34 = i2 + 7;
                        st.z0(110, (bArr[i34] >> 7) & 1);
                        st.z0(111, (bArr[i34] >> 6) & 1);
                        st.z0(112, (bArr[i34] >> 5) & 1);
                        int i35 = i2 + 8;
                        st.z0(149, (bArr[i35] >> 5) & 7);
                        st.z0(150, (bArr[i35] >> 4) & 1);
                        st.z0(151, (bArr[i35] >> 3) & 1);
                        break;
                    case 57:
                        int i36 = i2 + 2;
                        st.z0(113, (bArr[i36] >> 0) & 1);
                        st.z0(114, 3 & (bArr[i36] >> 5));
                        st.z0(115, (bArr[i36] >> 4) & 1);
                        break;
                    case 58:
                        int i37 = i2 + 2;
                        st.z0(135, (bArr[i37] >> 0) & 1);
                        st.z0(136, (bArr[i37] >> 1) & 1);
                        st.z0(137, (bArr[i37] >> 2) & 1);
                        st.z0(138, (bArr[i37] >> 3) & 1);
                        st.z0(139, (bArr[i37] >> 4) & 1);
                        st.z0(140, (bArr[i37] >> 5) & 1);
                        int i38 = i2 + 3;
                        st.z0(141, (bArr[i38] >> 4) & 15);
                        st.z0(142, 3 & (bArr[i38] >> 2));
                        st.z0(143, (bArr[i38] >> 1) & 1);
                        st.z0(144, (bArr[i38] >> 0) & 1);
                        st.z0(145, bArr[i2 + 4] & 255);
                        st.z0(146, bArr[i2 + 5] & 255);
                        st.z0(147, bArr[i2 + 6] & 255);
                        st.z0(148, bArr[i2 + 7] & 255);
                        break;
                    case 59:
                        st.z0(124, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(125, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(126, bArr[i2 + 6] & 255);
                        st.z0(127, bArr[i2 + 7] & 255);
                        break;
                    case 60:
                        st.z0(128, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(129, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(130, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                        st.z0(131, bArr[i2 + 8] & 255);
                        st.z0(132, bArr[i2 + 11] & 255);
                        st.z0(133, (bArr[i2 + 10] & 255) | ((bArr[i2 + 9] << 8) & 65280));
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f11730s.j();
        u0.c.f17381m.d(this.f11733v);
        l0.b0.p0(this.f11734w);
        u0.c.f17369a.d(this.f11716e);
        st.r0(this.f11717f);
        st.r0(this.f11718g);
        l0.b0.o0(this.f11731t);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 163) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 198, 2, 8, iArr[0]);
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z.k.s(227, 200, 2, iArr[0], iArr[1]);
            } else if (i2 == 3) {
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
            } else if (i2 == 4) {
                b3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6], iArr[7], iArr[8], iArr[9]);
            }
        } else {
            if (iArr[0] == 20) {
                g3(iArr[1]);
                return;
            }
            z.k.s(227, 198, 2, iArr[0], iArr[1]);
        }
    }

    public final void b3(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        f11712z = i2;
        A = i3;
        B = i4;
        C = i5;
        D = i6;
        E = i7;
        F = i8;
        G = i9;
        H = i10;
        I = i11;
        z.k.s(227, 201, 8, i2, i3, i4, i5, i6, i7, ((i8 << 4) & 240) | (i9 & 15), ((i10 << 7) & 128) | ((i11 << 6) & 64));
        st.z0(153, f11712z);
        int iB = this.f11730s.b(2, 16);
        int i12 = f11712z;
        if (iB != i12) {
            this.f11730s.g(2, i12);
        }
        st.z0(154, A);
        int iB2 = this.f11730s.b(3, 7);
        int i13 = A;
        if (iB2 != i13) {
            this.f11730s.g(3, i13);
        }
        st.z0(155, B);
        int iB3 = this.f11730s.b(4, 7);
        int i14 = B;
        if (iB3 != i14) {
            this.f11730s.g(4, i14);
        }
        st.z0(156, C);
        int iB4 = this.f11730s.b(5, 7);
        int i15 = C;
        if (iB4 != i15) {
            this.f11730s.g(5, i15);
        }
        st.z0(157, D);
        int iB5 = this.f11730s.b(6, 7);
        int i16 = D;
        if (iB5 != i16) {
            this.f11730s.g(6, i16);
        }
        st.z0(158, E);
        int iB6 = this.f11730s.b(7, 7);
        int i17 = E;
        if (iB6 != i17) {
            this.f11730s.g(7, i17);
        }
        st.z0(159, F);
        int iB7 = this.f11730s.b(8, 0);
        int i18 = F;
        if (iB7 != i18) {
            this.f11730s.g(8, i18);
        }
        st.z0(160, G);
        int iB8 = this.f11730s.b(9, 3);
        int i19 = G;
        if (iB8 != i19) {
            this.f11730s.g(9, i19);
        }
        st.z0(161, H);
        int iB9 = this.f11730s.b(10, 1);
        int i20 = H;
        if (iB9 != i20) {
            this.f11730s.g(10, i20);
        }
        st.z0(162, I);
        int iB10 = this.f11730s.b(11, 1);
        int i21 = I;
        if (iB10 != i21) {
            this.f11730s.g(11, i21);
        }
    }

    public final void g3(int i2) {
        st.z0(152, i2);
        z.k.s(227, 198, 2, 20, i2);
        f11711y = i2;
        int iB = this.f11730s.b(1, 0);
        int i3 = f11711y;
        if (iB != i3) {
            this.f11730s.g(1, i3);
        }
    }
}
