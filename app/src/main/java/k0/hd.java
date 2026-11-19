package k0;

import android.content.pm.PackageManager;
import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.os.Process;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class hd extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5947e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f5948f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{13, 34}, new int[]{14, 35}, new int[]{15, 29}, new int[]{16, 6}, new int[]{23, 1}, new int[]{43, 5}, new int[]{44, 74}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f5949g = {new int[]{1, 25}, new int[]{37, 1}, new int[]{43, 5}, new int[]{55, 55}, new int[]{67, 2}, new int[]{69, 7}, new int[]{70, 8}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5950h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5951i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f5952j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5953k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f5954l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f5955m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f5956n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f5957o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f5958p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f5959q = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hd.this.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hd hdVar = hd.this;
            hdVar.f5950h = 0;
            hdVar.f5951i = 0;
            l0.b0.b(hdVar.f5955m);
            hd.this.f5953k = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hd hdVar = hd.this;
            int i2 = hdVar.f5953k - 1;
            hdVar.f5953k = i2;
            if (i2 <= 0) {
                l0.b0.p0(hdVar.f5955m);
                hd.this.f5953k = 5;
                return;
            }
            if (u0.b.f17301a0 == 1) {
                z.k.s(227, 3, 106, 5, 1, 135);
                int i3 = pt.f9195c;
                if (i3 != 0) {
                    if (i3 == 8) {
                        z.k.s(227, 2, 36, 11, 53);
                        return;
                    }
                    if (i3 == 10) {
                        z.k.s(227, 2, 36, 14, 53);
                        return;
                    }
                    if (i3 == 25) {
                        z.k.s(227, 2, 36, 21, 53);
                        return;
                    }
                    if (i3 != 28) {
                        if (i3 != 32) {
                            if (i3 != 14) {
                                if (i3 != 15) {
                                    switch (i3) {
                                        case 38:
                                            z.k.s(227, 2, 36, 29, 53);
                                            break;
                                        case 39:
                                            z.k.s(227, 2, 36, 18, 53);
                                            break;
                                        case 40:
                                            z.k.s(227, 2, 36, 24, 53);
                                            break;
                                        case 41:
                                            z.k.s(227, 2, 36, 26, 53);
                                            break;
                                        case 42:
                                            z.k.s(227, 2, 36, 27, 53);
                                            break;
                                        case 43:
                                            z.k.s(227, 2, 36, 28, 53);
                                            break;
                                    }
                                    return;
                                }
                            }
                        }
                        z.k.s(227, 2, 36, 20, 53);
                        return;
                    }
                    z.k.s(227, 2, 36, 22, 53);
                    return;
                }
                z.k.s(227, 2, 36, 19, 53);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 8) {
                hd.this.e3((byte) -110, u0.b.l3);
            } else {
                hd.this.e3((byte) -110, " ");
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.D == 8) {
                hd.this.e3((byte) -109, u0.b.n3);
            } else {
                hd.this.e3((byte) -109, " ");
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = y0.f.f18032c;
            if (i2 > 30) {
                i2 = 30;
            }
            z.k.s(227, 2, -116, 3, i2);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 10, -53, 0, time.hour, time.minute, 0, 0, DateFormat.is24HourFormat(App.c()) ? 1 : 0, time.year + DrmManagerClient.ERROR_UNKNOWN, time.month + 1, time.monthDay, 0);
        }
    }

    public static int b3() {
        int i2 = 3;
        switch (u0.b.D) {
            case 0:
            case 2:
            case 5:
            case 6:
                i2 = 12;
                break;
            case 1:
                int i3 = w0.d.f17791h;
                if (i3 - 65536 == 0) {
                    i2 = 1;
                } else if (1 == i3 - 65536) {
                    i2 = 2;
                } else if (2 != i3 - 65536) {
                    if (i3 + 0 != 0) {
                        i2 = 1 != i3 - 0 ? 0 : 5;
                    } else {
                        i2 = 4;
                    }
                }
                break;
            case 3:
                i2 = 133;
                break;
            case 4:
                int i4 = o0.e.H;
                if (i4 == 1) {
                    i2 = 13;
                } else if (i4 != 2) {
                    i2 = i4 != 3 ? 0 : 13;
                } else {
                    i2 = 25;
                }
                break;
            case 7:
                i2 = 22;
                break;
            case 8:
            case 10:
                i2 = 13;
                break;
            case 9:
            default:
                i2 = 0;
                break;
        }
        if (u0.b.f17342o == 1) {
            return 16;
        }
        if (u0.b.f17315f == 0) {
            return 0;
        }
        return i2;
    }

    public static int c3() {
        int i2 = 3;
        switch (u0.b.D) {
            case 0:
                i2 = 9;
                break;
            case 1:
                int i3 = w0.d.f17791h;
                if (i3 - 65536 == 0) {
                    i2 = 1;
                } else if (1 == i3 - 65536) {
                    i2 = 2;
                } else if (2 != i3 - 65536) {
                    if (i3 + 0 != 0) {
                        i2 = 1 != i3 - 0 ? 0 : 5;
                    } else {
                        i2 = 4;
                    }
                }
                break;
            case 2:
            case 3:
                i2 = 10;
                break;
            case 4:
                int i4 = o0.e.H;
                if (i4 != 1) {
                    i2 = (i4 != 2 && i4 != 3) ? 0 : 13;
                } else {
                    i2 = 7;
                }
                break;
            case 5:
                i2 = 12;
                break;
            case 6:
                i2 = 8;
                break;
            case 7:
                i2 = 11;
                break;
            case 8:
            case 10:
                i2 = 13;
                break;
            case 9:
            default:
                i2 = 0;
                break;
        }
        if (u0.b.f17342o == 1) {
            return 16;
        }
        if (u0.b.f17315f == 0) {
            return 0;
        }
        return i2;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(this.f5954l, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8838o = 1;
        int i2 = pt.f9195c;
        if (i2 != 25 && i2 != 28 && i2 != 32 && i2 != 38 && i2 != 40) {
            switch (i2) {
                case 42:
                case 43:
                case 44:
                    otVar.f8832i = 1;
                    break;
            }
        } else {
            otVar.f8832i = 1;
        }
        if (i2 != 0) {
            if (i2 != 8) {
                if (i2 != 28 && i2 != 32 && i2 != 14 && i2 != 15) {
                    if (i2 != 43) {
                        if (i2 != 44) {
                            switch (i2) {
                                case 39:
                                    break;
                                case 40:
                                    break;
                                case 41:
                                    break;
                                default:
                                    w0.e.f17810a.a(this.f5952j, 1);
                                    w0.e.f17814e.a(this.f5952j, 1);
                                    u0.c.f17369a.a(this.f5952j, 1);
                                    u0.c.f17383o.a(this.f5956n, 1);
                                    u0.c.f17385q.a(this.f5957o, 1);
                                    st.A(this.f5959q);
                                    break;
                            }
                        }
                    }
                }
            }
            st.A(this.f5959q);
            return;
        }
        y0.g.f18089d.a(this.f5958p, 1);
        st.A(this.f5959q);
        w0.e.f17810a.a(this.f5952j, 1);
        w0.e.f17814e.a(this.f5952j, 1);
        u0.c.f17369a.a(this.f5952j, 1);
        u0.c.f17383o.a(this.f5956n, 1);
        u0.c.f17385q.a(this.f5957o, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        byte b2 = bArr[i2 + 1];
        if (b2 == -121) {
            int i11 = bArr[i2 + 2] & 255;
            int i12 = bArr[i2 + 3] & 255;
            int i13 = bArr[i2 + 4] & 255;
            int i14 = bArr[i2 + 5] & 255;
            int i15 = bArr[i2 + 6] & 255;
            int i16 = bArr[i2 + 7] & 255;
            int i17 = bArr[i2 + 8] & 255;
            int i18 = bArr[i2 + 9] & 255;
            int i19 = (i11 >> 7) & 1;
            st.z0(100, i19);
            int i20 = i19 << 8;
            st.z0(101, i20 | ((i13 >> 7) & 1));
            st.z0(102, i20 | ((i13 >> 5) & 3));
            st.z0(103, (((i11 >> 6) & 1) << 8) | ((i13 >> 4) & 1));
            st.z0(104, (((i11 >> 5) & 1) << 8) | ((i13 >> 3) & 1));
            st.z0(105, (((i11 >> 4) & 1) << 8) | ((i13 >> 2) & 1));
            st.z0(106, (((i11 >> 3) & 1) << 8) | ((i13 >> 1) & 1));
            st.z0(107, ((i13 >> 0) & 1) | (((i11 >> 2) & 1) << 8));
            st.z0(108, (((i11 >> 1) & 1) << 8) | ((i14 >> 6) & 3));
            st.z0(135, (((i12 >> 0) & 1) << 8) | ((i14 >> 5) & 1));
            st.z0(109, (((i11 >> 0) & 1) << 8) | (i14 & 31));
            st.z0(110, (((i12 >> 7) & 1) << 8) | ((i15 >> 4) & 15));
            st.z0(111, (((i12 >> 6) & 1) << 8) | ((i15 >> 3) & 1));
            st.z0(112, (((i12 >> 5) & 1) << 8) | ((i15 >> 2) & 1));
            st.z0(113, (((i12 >> 4) & 1) << 8) | ((i15 >> 1) & 1));
            st.z0(114, (((i12 >> 3) & 1) << 8) | ((i15 >> 0) & 1));
            st.z0(115, (((i12 >> 2) & 1) << 8) | ((i16 >> 7) & 1));
            st.z0(116, (((i12 >> 1) & 1) << 8) | ((i16 >> 5) & 3));
            st.z0(119, (i16 >> 4) & 1);
            st.z0(120, (i16 >> 3) & 1);
            st.z0(121, (((i18 >> 4) & 1) << 8) | ((i17 >> 5) & 1));
            st.z0(118, (((i18 >> 3) & 1) << 8) | ((i17 >> 4) & 1));
            st.z0(117, (((i18 >> 5) & 1) << 8) | ((i17 >> 3) & 1));
            st.z0(122, (((i18 >> 2) & 1) << 8) | ((i17 >> 2) & 1));
            st.z0(123, (((i18 >> 1) & 1) << 8) | ((i17 >> 1) & 1));
            st.z0(124, (((i18 >> 0) & 1) << 8) | ((i17 >> 0) & 1));
            return;
        }
        if (b2 == -24) {
            if (st.l0()) {
                return;
            }
            if (bArr[i2 + 5] != 0) {
                st.a(1);
                return;
            } else {
                st.a(0);
                return;
            }
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 65) {
            int i21 = i2 + 6;
            int i22 = bArr[i21] & 255;
            int i23 = i2 + 7;
            int i24 = bArr[i23] & 255;
            int i25 = i2 + 8;
            int i26 = bArr[i25] & 255;
            int i27 = i2 + 9;
            int i28 = bArr[i27] & 255;
            if (i22 == 0 && i24 == 0 && i26 == 0 && i28 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i22 || l0.c0.f13058h != i24 || l0.c0.f13059i != i26 || l0.c0.f13060j != i28) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 8;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i22;
            l0.c0.f13058h = i24;
            l0.c0.f13059i = i26;
            l0.c0.f13060j = i28;
            u0.d.R2(l0.c0.b1(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.b1(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.b1(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.b1(bArr[i2 + 5] & 255));
            u0.d.D2(l0.c0.b1(bArr[i21] & 255));
            u0.d.E2(l0.c0.b1(bArr[i23] & 255));
            u0.d.F2(l0.c0.b1(bArr[i25] & 255));
            u0.d.G2(l0.c0.b1(bArr[i27] & 255));
            return;
        }
        if (b2 == 97) {
            int i29 = bArr[i2 + 2] & 255;
            byte b3 = bArr[i2 + 3];
            int i30 = bArr[i2 + 4] & 255;
            int i31 = bArr[i2 + 5] & 255;
            int i32 = bArr[i2 + 6] & 255;
            byte b4 = bArr[i2 + 7];
            byte b5 = bArr[i2 + 8];
            byte b6 = bArr[i2 + 9];
            int i33 = ((i29 >> 0) & 1) << 8;
            st.z0(125, (7 & (i30 >> 3)) | i33);
            st.z0(126, ((i30 >> 2) & 1) | i33);
            st.z0(127, ((i30 >> 1) & 1) | i33);
            st.z0(128, ((i30 >> 0) & 1) | i33);
            st.z0(129, (255 & i31) | i33);
            st.z0(130, (((i29 >> 5) & 1) << 8) | ((i32 >> 5) & 1));
            st.z0(131, (((i29 >> 4) & 1) << 8) | ((i32 >> 4) & 1));
            st.z0(132, (3 & (i32 >> 2)) | (((i29 >> 3) & 1) << 8));
            st.z0(133, (((i29 >> 2) & 1) << 8) | ((i32 >> 1) & 1));
            st.z0(134, (((i29 >> 1) & 1) << 8) | ((i32 >> 0) & 1));
            return;
        }
        if (b2 == 17) {
            byte b7 = bArr[i2 + 4];
            byte b8 = bArr[i2 + 5];
            this.f5945c = b7 & 255;
            int i34 = 0;
            while (true) {
                iArr = this.f5948f;
                if (i34 >= iArr.length) {
                    break;
                }
                int i35 = this.f5945c;
                if (i35 == iArr[i34][0]) {
                    if (i35 == 0) {
                        break;
                    }
                    this.f5944b = i34;
                    break;
                }
                i34++;
            }
            if ((b8 & 255) == 0) {
                int i36 = this.f5944b;
                if (i36 < iArr.length) {
                    i4 = 255;
                    if (i36 != 255) {
                        l0.b0.l0(iArr[i36][1], 1);
                    }
                } else {
                    i4 = 255;
                }
                this.f5944b = i4;
            } else if (i34 < iArr.length) {
                l0.b0.l0(iArr[i34][1], 0);
            }
            st.i(bArr[i2 + 9], bArr[i2 + 8], true, 10000);
            return;
        }
        if (b2 == 18) {
            byte b9 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b9 >> 6) & 1);
                st.z0(2, (b9 >> 7) & 1);
            } else {
                st.z0(1, (b9 >> 7) & 1);
                st.z0(2, (b9 >> 6) & 1);
            }
            st.z0(3, (b9 >> 5) & 1);
            st.z0(4, (b9 >> 4) & 1);
            st.z0(5, (b9 >> 3) & 1);
            return;
        }
        if (b2 == 33) {
            this.f5946d = bArr[i2 + 2] & 255;
            byte b10 = bArr[i2 + 3];
            int i37 = 0;
            while (true) {
                iArr2 = this.f5949g;
                if (i37 >= iArr2.length) {
                    break;
                }
                int i38 = this.f5946d;
                if (i38 == iArr2[i37][0]) {
                    if (i38 == 0) {
                        break;
                    }
                    this.f5947e = i37;
                    break;
                }
                i37++;
            }
            if ((b10 & 255) != 0) {
                if (i37 < iArr2.length) {
                    l0.b0.l0(iArr2[i37][1], 0);
                    return;
                }
                return;
            }
            int i39 = this.f5947e;
            if (i39 < iArr2.length) {
                i5 = 255;
                if (i39 != 255) {
                    l0.b0.l0(iArr2[i39][1], 1);
                }
            } else {
                i5 = 255;
            }
            this.f5947e = i5;
            return;
        }
        if (b2 == 34) {
            byte b11 = bArr[i2 + 2];
            byte b12 = bArr[i2 + 3];
            if (b11 == 1 && b12 != (i6 = this.f5950h)) {
                if (b12 > i6) {
                    for (int i40 = 0; i40 < b12 - this.f5950h; i40++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (b12 < i6) {
                    for (int i41 = 0; i41 < this.f5950h - b12; i41++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                this.f5950h = b12;
                return;
            }
            return;
        }
        if (b2 != 49) {
            if (b2 != 50) {
                return;
            }
            int i42 = i2 + 4;
            int i43 = i2 + 5;
            st.z0(99, ((bArr[i42] << 8) & 65535) | (bArr[i43] & 255));
            st.z0(1032, ((bArr[i42] << 8) & 65280) | (bArr[i43] & 255));
            st.z0(1031, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] << 8) & 65280));
            return;
        }
        byte b13 = bArr[i2 + 2];
        byte b14 = bArr[i2 + 3];
        byte b15 = bArr[i2 + 4];
        byte b16 = bArr[i2 + 6];
        byte b17 = bArr[i2 + 7];
        int i44 = i2 + 8;
        byte b18 = bArr[i44];
        int i45 = i2 + 9;
        byte b19 = bArr[i45];
        st.z0(10, (b13 >> 6) & 1);
        st.z0(53, (b13 >> 5) & 1);
        st.z0(13, (b13 >> 3) & 1);
        st.z0(11, (b14 >> 6) & 1);
        st.z0(12, (b14 >> 4) & 1);
        st.z0(14, (b14 >> 2) & 1);
        st.z0(17, (b15 >> 6) & 1);
        st.z0(16, (b15 >> 5) & 1);
        st.z0(65, (b15 >> 4) & 1);
        if (b16 == 1) {
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 1;
        } else if (b16 == 3) {
            i10 = 0;
            i7 = 0;
            i9 = 0;
            i8 = 1;
        } else if (b16 == 5) {
            i10 = 0;
            i9 = 0;
            i7 = 1;
            i8 = 1;
        } else if (b16 != 6) {
            switch (b16) {
                case 11:
                    i10 = 0;
                    i7 = 0;
                    i8 = 0;
                    i9 = 1;
                    break;
                case 12:
                    i10 = 0;
                    i7 = 0;
                    i8 = 1;
                    i9 = i8;
                    break;
                case 13:
                    i10 = 0;
                    i8 = 0;
                    i7 = 1;
                    i9 = 1;
                    break;
                case 14:
                    i10 = 0;
                    i7 = 1;
                    i8 = i7;
                    i9 = i8;
                    break;
                default:
                    i10 = 0;
                    i7 = 0;
                    i8 = i7;
                    i9 = i8;
                    break;
            }
        } else {
            i10 = 0;
            i8 = 0;
            i9 = 0;
            i7 = 1;
        }
        st.z0(77, b16 & 255);
        st.z0(49, i10);
        st.z0(19, i7);
        st.z0(20, i8);
        st.z0(18, i9);
        st.z0(21, b17);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b18 = bArr[i45];
            b19 = bArr[i44];
        }
        byte b20 = b19;
        int i46 = b18 & 255;
        if (i46 == 254) {
            st.z0(27, -2);
        } else if (i46 != 255) {
            st.z0(27, i46 * 5);
        } else {
            st.z0(27, -3);
        }
        int i47 = b20 & 255;
        if (i47 == 254) {
            st.z0(28, -2);
        } else if (i47 != 255) {
            st.z0(28, i47 * 5);
        } else {
            st.z0(28, -3);
        }
        int i48 = bArr[i2 + 13] & 255;
        int i49 = (i48 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR;
        if (i48 == 0) {
            u0.d.A3(0);
        } else {
            u0.d.A3(i49);
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f5959q);
        u0.c.f17381m.d(this.f5954l);
        y0.g.f18089d.d(this.f5958p);
        w0.e.f17810a.d(this.f5952j);
        w0.e.f17814e.d(this.f5952j);
        u0.c.f17369a.d(this.f5952j);
        u0.c.f17383o.d(this.f5956n);
        u0.c.f17385q.d(this.f5957o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 136) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 2, 61, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            if (iArr[0] == 170 && iArr[1] == 254) {
                z.k.s(227, 2, -3, 4, 8);
                return;
            } else {
                z.k.s(227, 2, -116, iArr[0], iArr[1]);
                return;
            }
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, 2, PackageManager.INSTALL_PARSE_FAILED_UNEXPECTED_EXCEPTION, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1005) {
            a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CAMERA_MODE = ints[0]  = " + iArr[0]);
            z.k.s(227, 2, -3, 4, iArr[0] + 4);
            return;
        }
        if (i2 == 1029 && T2(iArr, 2)) {
            int iW = (iArr[1] * Process.MEDIA_RW_GID) / a.f.w();
            int i3 = (iArr[2] * CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR) / a.f.i();
            if (iArr[1] == 1) {
                z.k.s(227, 6, 44, 1, (iW >> 8) & 255, iW & 255, (i3 >> 8) & 255, i3 & 255, 0);
            }
        }
    }

    public void a3() {
        int[] iArr = new int[15];
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            iArr[i3] = 32;
        }
        iArr[0] = 13;
        iArr[1] = 145;
        if (pt.f9195c == 20) {
            iArr[2] = c3();
        } else {
            iArr[2] = b3();
        }
        if (u0.b.f17315f == 1) {
            int i4 = u0.b.D;
            if (i4 == 1) {
                iArr[3] = 48;
                iArr[4] = ((w0.d.f17793j & 255) % 6) + 1 + 48;
                int i5 = w0.d.f17791h;
                if (i5 - 65536 == 0 || 1 == i5 - 65536 || 2 == i5 - 65536) {
                    int i6 = w0.d.f17792i;
                    iArr[6] = i6 / 10000 == 0 ? (i6 / 10000) + 32 : (i6 / 10000) + 48;
                    iArr[7] = ((i6 % 10000) / 1000) + 48;
                    iArr[8] = ((i6 % 1000) / 100) + 48;
                    iArr[9] = 46;
                    iArr[10] = ((i6 % 100) / 10) + 48;
                } else {
                    int i7 = w0.d.f17792i;
                    if ((i7 % 10000) / 1000 == 1) {
                        iArr[6] = ((i7 % 10000) / 1000) + 48;
                        iArr[7] = ((i7 % 1000) / 100) + 48;
                        iArr[8] = ((i7 % 100) / 10) + 48;
                        iArr[9] = (i7 % 10) + 48;
                    } else {
                        iArr[6] = 48;
                        iArr[7] = ((i7 % 1000) / 100) + 48;
                        iArr[8] = ((i7 % 100) / 10) + 48;
                        iArr[9] = (i7 % 10) + 48;
                    }
                }
            } else if (i4 == 4) {
                int i8 = o0.e.B;
                if (i8 <= 999) {
                    int i9 = i8 / 100;
                    iArr[4] = (i8 / 100) + 48;
                    int i10 = (i8 % 100) / 10;
                    iArr[5] = ((i8 % 100) / 10) + 48;
                    iArr[6] = (i8 % 10) + 48;
                } else {
                    iArr[4] = 57;
                    iArr[5] = 57;
                    iArr[6] = 57;
                }
                iArr[7] = 32;
                int i11 = o0.e.f16789r;
                iArr[8] = ((i11 / 60) / 10) + 48;
                iArr[9] = ((i11 / 60) % 10) + 48;
                iArr[10] = 58;
                iArr[11] = ((i11 % 60) / 10) + 48;
                iArr[12] = ((i11 % 60) % 10) + 48;
            } else if (i4 == 8) {
                int i12 = u0.b.u3;
                if (i12 <= 999) {
                    int i13 = i12 / 100;
                    iArr[4] = (i12 / 100) + 48;
                    int i14 = (i12 % 100) / 10;
                    iArr[5] = ((i12 % 100) / 10) + 48;
                    iArr[6] = (i12 % 10) + 48;
                } else {
                    iArr[4] = 57;
                    iArr[5] = 57;
                    iArr[6] = 57;
                }
                iArr[7] = 32;
                int i15 = u0.b.w3;
                iArr[8] = ((i15 / 60) / 10) + 48;
                iArr[9] = ((i15 / 60) % 10) + 48;
                iArr[10] = 58;
                iArr[11] = ((i15 % 60) / 10) + 48;
                iArr[12] = ((i15 % 60) % 10) + 48;
            }
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i2 < 15) {
            int i16 = i2 + 1;
            iArr2[i16] = (byte) iArr[i2];
            i2 = i16;
        }
        z.k.s(iArr2);
    }

    public final void e3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[35];
        byte[] bytes = str.getBytes();
        iArr[0] = 227;
        iArr[1] = 32;
        iArr[2] = b2;
        int length = bytes.length <= 32 ? bytes.length : 32;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2 + 3] = bytes[i2];
        }
        z.k.s(iArr);
    }
}
