package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class w0 extends nt {
    public static int A;
    public static int B;
    public static int C;
    public static int D;
    public static int E;
    public static int F;
    public static int G;
    public static int H;
    public static int I;
    public static int J;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f11526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f11527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f11528m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f11529n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f11530o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f11531p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int f11532q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f11533r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f11534s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f11535t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f11536u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f11537v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f11538w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f11539x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f11540y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f11541z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11545e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11542b = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11546f = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f11547g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 4}, new int[]{9, 3}, new int[]{10, 55}, new int[]{11, 2}, new int[]{12, 9}, new int[]{13, 34}, new int[]{14, 35}, new int[]{15, 29}, new int[]{16, -1}, new int[]{17, 3}, new int[]{18, 4}, new int[]{19, 18}, new int[]{20, -1}, new int[]{21, -1}, new int[]{22, 25}, new int[]{64, 18}, new int[]{129, 40}, new int[]{130, 41}, new int[]{131, 42}, new int[]{132, 43}, new int[]{133, 44}, new int[]{134, 45}, new int[]{135, -1}, new int[]{136, 12}, new int[]{137, 2}, new int[]{138, -1}, new int[]{139, -1}, new int[]{140, 3}, new int[]{141, 4}, new int[]{142, 27}, new int[]{143, 28}, new int[]{144, 6}, new int[]{145, 21}, new int[]{146, 58}, new int[]{147, 18}, new int[]{148, 29}, new int[]{149, 11}, new int[]{150, -1}, new int[]{151, 0}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f11548h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f11549i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f11550j = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1) {
                z.k.s(227, 2, 123, 11, -128);
            } else {
                z.k.s(227, 2, 123, 11, 0);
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
            z.k.s(227, 10, -53, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, DateFormat.is24HourFormat(App.c()) ? 1 : 0, 0, 0, 0, 0);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w0.this.c3(u0.b.N3);
        }
    }

    public static int a3(int i2) {
        if (i2 > 7) {
            return 15;
        }
        return (i2 * 10) / 7;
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
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        st.A(this.f11549i);
        u0.c.f17392x.a(this.f11550j, 1);
        if (pt.a()) {
            u0.c.f17374f.a(this.f11548h, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        byte b2 = bArr[i2 + 1];
        if (b2 == -127) {
            byte b3 = bArr[i2 + 2];
            st.z0(132, (b3 >> 7) & 1);
            st.z0(133, (b3 >> 6) & 1);
            st.z0(134, (b3 >> 5) & 1);
            st.z0(135, (b3 >> 4) & 1);
            st.z0(136, (b3 >> 3) & 1);
            st.z0(137, (b3 >> 2) & 1);
            st.z0(138, (b3 >> 1) & 1);
            st.z0(120, bArr[i2 + 3] & 255);
            st.z0(121, bArr[i2 + 4] & 255);
            st.z0(122, bArr[i2 + 5] & 255);
            st.z0(123, bArr[i2 + 6] & 255);
            st.z0(124, bArr[i2 + 7] & 255);
            st.z0(125, bArr[i2 + 8] & 255);
        }
        if (b2 == -63) {
            int i4 = i2 + 2;
            int i5 = i2 + 3;
            st.z0(130, ((bArr[i4] & 32) << 2) | ((bArr[i5] & 32) >> 5));
            st.z0(131, ((bArr[i5] & 6) >> 1) | ((bArr[i4] & 8) << 4));
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 49) {
            if (pt.a()) {
                l0.h0.u(bArr[i2 + 13] & 255);
                return;
            }
            return;
        }
        if (b2 == 118) {
            byte b4 = bArr[i2 + 2];
            st.z0(109, (b4 >> 7) & 1);
            st.z0(117, (b4 >> 6) & 1);
            st.z0(110, ((b4 & 48) >> 4) & 255);
            st.z0(118, (b4 >> 3) & 1);
            st.z0(119, b4 & 7 & 255);
            byte b5 = bArr[i2 + 3];
            st.z0(107, (b5 >> 7) & 1);
            st.z0(108, (b5 >> 6) & 1);
            st.z0(111, (b5 >> 3) & 1);
            st.z0(112, (b5 >> 2) & 1);
            st.z0(113, (b5 >> 0) & 3);
            return;
        }
        if (b2 == 121) {
            byte b6 = bArr[i2 + 2];
            st.z0(126, (b6 >> 7) & 1);
            st.z0(127, (b6 >> 6) & 1);
            st.z0(128, (b6 >> 5) & 1);
            st.z0(129, (b6 >> 4) & 1);
            return;
        }
        if (b2 == 33) {
            if (pt.a()) {
                this.f11545e = 128 | (bArr[i2 + 2] & 255);
                byte b7 = bArr[i2 + 3];
                int i6 = 0;
                while (true) {
                    iArr = this.f11547g;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    int i7 = this.f11545e;
                    if (i7 == iArr[i6][0]) {
                        if (i7 == 0) {
                            break;
                        }
                        this.f11546f = i6;
                        break;
                    }
                    i6++;
                }
                if ((b7 & 255) != 0) {
                    if (i6 < iArr.length) {
                        l0.b0.l0(iArr[i6][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i8 = this.f11546f;
                    if (i8 < iArr.length && i8 != 255) {
                        l0.b0.l0(iArr[i8][1], 1);
                    }
                    this.f11546f = 255;
                    return;
                }
            }
            return;
        }
        if (b2 == 34) {
            if (pt.a()) {
                int i9 = i2 + 2;
                if (bArr[i9] == 1) {
                    int i10 = i2 + 3;
                    if (bArr[i10] != 0) {
                        if ((bArr[i10] & 255) < 128) {
                            u0.d.O1();
                            return;
                        } else {
                            u0.d.M1();
                            return;
                        }
                    }
                }
                if (bArr[i9] == 2 || bArr[i9] == 3) {
                    int i11 = i2 + 3;
                    if (bArr[i11] != 0) {
                        if ((bArr[i11] & 255) < 128) {
                            u0.d.I1();
                            return;
                        } else {
                            u0.d.B1();
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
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
        if (b2 == 66) {
            st.z0(114, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280));
            return;
        }
        switch (b2) {
            case 17:
                int i12 = i2 + 4;
                int i13 = bArr[i12] & 255;
                int i14 = i2 + 5;
                int i15 = bArr[i14] & 255;
                if (i13 == 20 && i15 == 1) {
                    pt.f9201f[115].s(115, new int[]{1}, null, null);
                }
                if (pt.a()) {
                    if ((bArr[i2 + 2] & 255 & 32) == 32) {
                        u0.d.C2(1);
                    } else {
                        u0.d.C2(0);
                    }
                    byte b8 = bArr[i12];
                    byte b9 = bArr[i14];
                    this.f11544d = b8 & 255;
                    int i16 = 0;
                    while (true) {
                        iArr2 = this.f11547g;
                        if (i16 < iArr2.length) {
                            int i17 = this.f11544d;
                            if (i17 != iArr2[i16][0]) {
                                i16++;
                            } else if (i17 != 0) {
                                this.f11543c = i16;
                            }
                        }
                    }
                    if ((b9 & 255) == 0) {
                        int i18 = this.f11543c;
                        if (i18 < iArr2.length && i18 != 255) {
                            l0.b0.l0(iArr2[i18][1], 1);
                        }
                        this.f11543c = 255;
                    } else if (i16 < iArr2.length) {
                        l0.b0.l0(iArr2[i16][1], 0);
                    }
                    st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
                }
                break;
            case 18:
                byte b10 = bArr[i2 + 4];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b10 >> 6) & 1);
                    st.z0(2, (b10 >> 7) & 1);
                } else {
                    st.z0(1, (b10 >> 7) & 1);
                    st.z0(2, (b10 >> 6) & 1);
                }
                st.z0(3, (b10 >> 5) & 1);
                st.z0(4, (b10 >> 4) & 1);
                st.z0(5, (b10 >> 3) & 1);
                break;
            case 19:
                st.z0(102, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(103, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(98, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 20:
                st.z0(104, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(99, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(100, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 21:
                st.z0(101, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(105, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(106, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f11549i);
        u0.c.f17392x.d(this.f11550j);
        u0.c.f17374f.d(this.f11548h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 139) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 51) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, 2, -54, 5, (byte) iArr[0]);
        }
        if (i2 == 53) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, 2, -54, 3, (byte) iArr[0]);
            return;
        }
        switch (i2) {
            case 0:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(1, iArr[0]);
                    break;
                }
                break;
            case 1:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(2, iArr[0]);
                    break;
                }
                break;
            case 2:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(11, 0);
                    break;
                }
                break;
            case 3:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(4, iArr[0]);
                    break;
                }
                break;
            case 4:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(5, iArr[0]);
                    break;
                }
                break;
            case 5:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] < 0) {
                        iArr[0] = 0;
                    } else if (iArr[0] > 3) {
                        iArr[0] = 3;
                    }
                    e3(6, iArr[0]);
                    break;
                }
                break;
            case 6:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(8, iArr[0]);
                    break;
                }
                break;
            case 7:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] < 0) {
                        iArr[0] = 0;
                    } else if (iArr[0] > 3) {
                        iArr[0] = 3;
                    }
                    e3(9, iArr[0]);
                    break;
                }
                break;
            case 8:
                if (iArr != null && iArr.length > 0) {
                    e3(10, iArr[0]);
                    break;
                }
                break;
            case 9:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(12, iArr[0]);
                    break;
                }
                break;
            case 10:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    e3(13, iArr[0]);
                    break;
                }
                break;
            case 11:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(1, iArr[0]);
                    break;
                }
                break;
            case 12:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(2, iArr[0]);
                    break;
                }
                break;
            case 13:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(3, iArr[0]);
                    break;
                }
                break;
            case 14:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(4, iArr[0]);
                    break;
                }
                break;
            case 15:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f3(5, iArr[0]);
                    break;
                }
                break;
            case 16:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f11526k = iArr[0];
                    h3();
                    break;
                }
                break;
            case 17:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f11527l = iArr[0];
                    h3();
                    break;
                }
                break;
            case 18:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f11539x = iArr[0];
                    b3();
                    break;
                }
                break;
            case 19:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    f11540y = iArr[0];
                    b3();
                    break;
                }
                break;
            case 20:
                z.k.s(227, 2, -116, 1, -1);
                break;
            default:
                switch (i2) {
                    case 24:
                        if (iArr != null && iArr.length > 0) {
                            g3(iArr[0]);
                            break;
                        }
                        break;
                    case 25:
                        if (iArr != null && iArr.length > 0) {
                            f11528m = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 26:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            f11529n = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 27:
                        if (iArr != null && iArr.length > 0) {
                            f11530o = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 28:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            f11531p = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 29:
                        if (iArr != null && iArr.length > 0) {
                            f11532q = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 30:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            f11533r = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 31:
                        if (iArr != null && iArr.length > 0) {
                            f11534s = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 32:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            f11535t = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 33:
                        if (iArr != null && iArr.length > 0) {
                            f11536u = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 34:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            f11537v = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 35:
                        if (iArr != null && iArr.length > 0) {
                            f11538w = iArr[0];
                            h3();
                            break;
                        }
                        break;
                    case 36:
                        if (iArr != null && iArr.length > 0) {
                            f11541z = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 37:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            A = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 38:
                        if (iArr != null && iArr.length > 0) {
                            B = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 39:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            C = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 40:
                        if (iArr != null && iArr.length > 0) {
                            D = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 41:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            E = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 42:
                        if (iArr != null && iArr.length > 0) {
                            F = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 43:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            G = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 44:
                        if (iArr != null && iArr.length > 0) {
                            H = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 45:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            I = iArr[0];
                            b3();
                            break;
                        }
                        break;
                    case 46:
                        if (iArr != null && iArr.length > 0) {
                            J = iArr[0];
                            b3();
                            break;
                        }
                        break;
                }
                break;
        }
    }

    public final void b3() {
        z.k.s(227, 10, -117, (byte) ((f11539x << 7) | (f11540y << 6) | (A << 5) | (C << 4) | (E << 3) | (G << 2) | (I << 1)), (byte) f11541z, (byte) B, (byte) D, (byte) F, (byte) H, (byte) J, 0, 0, 0);
    }

    public final void c3(int i2) {
        int[] iArr = new int[5];
        iArr[0] = 227;
        iArr[1] = 2;
        iArr[2] = -102;
        iArr[3] = 1;
        iArr[4] = i2 != 0 ? 2 : 1;
        z.k.s(iArr);
    }

    public final void e3(int i2, int i3) {
        z.k.s(227, 2, 123, (byte) i2, (byte) i3);
    }

    public final void f3(int i2, int i3) {
        z.k.s(227, 2, 125, (byte) i2, (byte) i3);
    }

    public final void g3(int i2) {
        byte b2 = (byte) i2;
        z.k.s(227, 4, 27, b2, b2, 1, -1);
    }

    public final void h3() {
        z.k.s(227, 10, -118, (byte) ((f11526k << 7) | (f11527l << 6) | (f11529n << 5) | (f11531p << 4) | (f11533r << 3) | (f11535t << 2) | (f11537v << 1)), (byte) f11528m, (byte) f11530o, (byte) f11532q, (byte) f11534s, (byte) f11536u, (byte) f11538w, 0, 0, 0);
    }
}
