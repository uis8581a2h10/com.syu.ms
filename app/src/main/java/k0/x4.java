package k0;

import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class x4 extends nt {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int[] f12001n = new int[11];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12003c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12004d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 2}, new int[]{4, 12}, new int[]{5, 4}, new int[]{6, 3}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12005e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f12006f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f12007g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f12008h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f12009i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12010j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12011k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12012l = 255;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f12013m = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(x4.this.f12007g);
            x4.this.f12005e = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x4 x4Var = x4.this;
            int i2 = x4Var.f12005e - 1;
            x4Var.f12005e = i2;
            if (i2 <= 0) {
                l0.b0.p0(x4Var.f12007g);
                x4.this.f12005e = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            z.k.s(227, -1, 1, 127);
            z.k.s(227, -1, 1, 8);
            z.k.s(227, -1, 1, 9);
            z.k.s(227, -1, 1, 10);
            z.k.s(227, -1, 1, 12);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, -120, 7, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, (byte) time.second, 0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x4.a3();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x4.this.f12010j = u0.b.f17354s0;
            if (x4.this.f12010j > 360.0f) {
                x4.f3(x4.this, 360.0f);
            }
            if (x4.this.f12010j < 0.0f) {
                x4.f3(x4.this, 360.0f);
                x4 x4Var = x4.this;
                x4Var.f12010j = 360.0f - Math.abs(x4Var.f12010j);
            }
            if (x4.this.f12012l != x4.this.f12011k) {
                z.k.s(227, -122, 8, 1, 0, x4.this.f12012l & 255, (x4.this.f12012l >> 8) & 255, 0, 0, 0, 0);
                x4 x4Var2 = x4.this;
                x4Var2.f12011k = x4Var2.f12012l;
            }
        }
    }

    public static void a3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 135;
        iArr[1] = 8;
        iArr[2] = b3();
        int i3 = u0.b.D;
        if (i3 == 1) {
            iArr[3] = 1;
        } else if (i3 == 8 || i3 == 9 || i3 == 4 || i3 == 5 || i3 == 6) {
            iArr[3] = 16;
        } else {
            iArr[3] = 0;
        }
        if (i3 == 1) {
            iArr[4] = c3();
        } else {
            iArr[4] = 0;
        }
        if (u0.b.D == 1) {
            int i4 = w0.d.f17792i;
            iArr[6] = i4 >> 8;
            iArr[5] = i4 & 255;
        } else {
            iArr[5] = 0;
            iArr[6] = 0;
        }
        iArr[7] = 0;
        iArr[8] = 0;
        iArr[9] = 0;
        f12001n[0] = 227;
        boolean z2 = false;
        while (i2 < 10) {
            int[] iArr2 = f12001n;
            int i5 = i2 + 1;
            if (iArr2[i5] != iArr[i2]) {
                iArr2[i5] = iArr[i2];
                z2 = true;
            }
            i2 = i5;
        }
        if (z2) {
            z.k.s(f12001n);
        }
    }

    public static byte b3() {
        int i2 = u0.b.D;
        if (i2 == 1) {
            return (byte) 1;
        }
        if (i2 == 2 || i2 == 3) {
            return (byte) 5;
        }
        if (i2 == 4) {
            int i3 = o0.e.H;
            if (i3 == 1) {
                return (byte) 2;
            }
            if (i3 == 2) {
                return (byte) 9;
            }
            if (i3 != 3) {
                return (byte) 0;
            }
        } else {
            if (i2 == 5) {
                return (byte) 7;
            }
            if (i2 != 8 && i2 != 9) {
                return DhcpPacket.DHCP_HOST_NAME;
            }
        }
        return (byte) 8;
    }

    public static byte c3() {
        int i2 = w0.d.f17791h;
        return (i2 - 65536 == 0 || 1 == i2 - 65536 || 2 == i2 - 65536 || (i2 + 0 != 0 && 1 != i2 - 0)) ? (byte) 0 : (byte) 16;
    }

    public static /* synthetic */ float f3(x4 x4Var, float f2) {
        float f3 = x4Var.f12010j % f2;
        x4Var.f12010j = f3;
        return f3;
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
        otVar.f8830g = 0;
        otVar.f8838o = 0;
        o1.h.f16860a.a(this.f12013m, 1);
        st.A(this.f12008h);
        st.A(this.f12009i);
        w0.e.f17810a.a(this.f12009i, 1);
        w0.e.f17814e.a(this.f12009i, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f12003c = b3 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f12004d;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    int i5 = this.f12003c;
                    if (i5 == iArr[i4][0]) {
                        if (i5 == 0) {
                            break;
                        }
                        this.f12002b = i4;
                        break;
                    }
                    i4++;
                }
                if ((b4 & 255) != 0) {
                    if (i4 < iArr.length) {
                        l0.b0.l0(iArr[i4][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i6 = this.f12002b;
                    if (i6 < iArr.length && i6 != 255) {
                        l0.b0.l0(iArr[i6][1], 1);
                    }
                    this.f12002b = 255;
                }
            }
            return;
        }
        if (b2 == 3) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            byte b7 = bArr[i2 + 4];
            byte b8 = bArr[i2 + 5];
            byte b9 = bArr[i2 + 7];
            st.z0(10, (b5 >> 7) & 1);
            st.z0(11, (b5 >> 5) & 3);
            st.z0(13, (b5 >> 4) & 1);
            st.z0(65, (b5 >> 3) & 1);
            st.z0(16, (b5 >> 2) & 1);
            st.z0(14, (b5 >> 1) & 1);
            st.z0(12, b5 & 1);
            st.z0(18, (b6 >> 7) & 1);
            st.z0(19, (b6 >> 6) & 1);
            st.z0(20, (b6 >> 5) & 1);
            st.z0(53, (b6 >> 4) & 1);
            st.z0(21, b6 & DhcpPacket.DHCP_DOMAIN_NAME);
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                st.z0(27, b8 & 255);
                st.z0(28, 255 & b7);
            } else {
                st.z0(27, b7 & 255);
                st.z0(28, 255 & b8);
            }
            st.z0(58, (b9 >> 4) & 1);
            st.z0(30, (b9 >> 2) & 3);
            st.z0(29, b9 & 3);
            return;
        }
        if (b2 == 6) {
            int i7 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (i7 >> 7) & 1);
                st.z0(2, (i7 >> 6) & 1);
            } else {
                st.z0(1, (i7 >> 6) & 1);
                st.z0(2, (i7 >> 7) & 1);
            }
            st.z0(3, (i7 >> 4) & 1);
            st.z0(4, (i7 >> 5) & 1);
            st.z0(5, (i7 >> 3) & 1);
            st.z0(0, (i7 >> 2) & 1);
            return;
        }
        if (b2 == 12) {
            int i8 = i2 + 2;
            st.z0(125, 3 & (bArr[i8] >> 6));
            st.z0(126, (bArr[i8] >> 0) & 15);
            int i9 = i2 + 3;
            st.z0(127, (bArr[i9] >> 4) & 15);
            st.z0(128, (bArr[i9] >> 0) & 1);
            st.z0(129, (bArr[i2 + 4] << 24) | (bArr[i2 + 5] << 16) | (bArr[i2 + 6] << 8) | bArr[i2 + 7]);
            st.z0(130, bArr[i2 + 8] & 255);
            st.z0(131, bArr[i2 + 9] & 255);
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 8:
                byte b10 = bArr[i2 + 2];
                byte b11 = bArr[i2 + 3];
                st.z0(98, (b10 >> 0) & 1);
                st.z0(99, (b10 >> 1) & 1);
                st.z0(100, (b10 >> 2) & 3);
                st.z0(101, (b11 >> 0) & 1);
                byte b12 = bArr[i2 + 4];
                st.z0(102, (b12 >> 3) & 1);
                st.z0(103, (b12 >> 7) & 1);
                st.z0(105, (b12 >> 1) & 1);
                st.z0(104, (b12 >> 0) & 1);
                break;
            case 9:
                byte b13 = bArr[i2 + 2];
                byte b14 = bArr[i2 + 3];
                byte b15 = bArr[i2 + 4];
                st.z0(106, (b13 & 31) * 10);
                st.z0(107, (b13 >> 5) & 3);
                st.z0(108, b14 & 31);
                st.z0(109, b15 & 31);
                st.z0(110, (b14 >> 5) & 3);
                break;
            case 10:
                byte b16 = bArr[i2 + 2];
                byte b17 = bArr[i2 + 3];
                byte b18 = bArr[i2 + 4];
                st.z0(111, (b16 >> 2) & 1);
                st.z0(112, (b16 >> 3) & 1);
                st.z0(113, (b16 >> 4) & 1);
                st.z0(114, (b16 >> 0) & 1);
                st.z0(115, (b17 >> 3) & 1);
                st.z0(116, (b17 >> 4) & 1);
                st.z0(123, (b17 >> 7) & 1);
                st.z0(124, (b17 >> 6) & 1);
                st.z0(117, (b18 >> 7) & 1);
                st.z0(118, (b18 >> 6) & 1);
                st.z0(119, (b16 >> 6) & 3);
                st.z0(120, (b16 >> 1) & 1);
                st.z0(121, (b17 >> 5) & 1);
                st.z0(122, b17 & 3);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        o1.h.f16860a.d(this.f12013m);
        st.r0(this.f12008h);
        st.r0(this.f12009i);
        w0.e.f17810a.d(this.f12009i);
        w0.e.f17814e.d(this.f12009i);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 132) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, -125, 2, iArr[0], 0);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, -124, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            z.k.s(227, -1, 1, iArr[0]);
        } else if (i2 == 4 && iArr != null && iArr.length > 1) {
            z.k.s(227, -119, 8, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6], iArr[7]);
        }
    }
}
