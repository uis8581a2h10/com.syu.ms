package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class c7 extends nt implements o1.q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3886f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3891k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3882b = new byte[1024];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3883c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3884d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3885e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3887g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f3888h = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, -1}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 4}, new int[]{9, 3}, new int[]{10, 2}, new int[]{11, 2}, new int[]{12, 2}, new int[]{13, 34}, new int[]{14, 35}, new int[]{15, 29}, new int[]{16, -1}, new int[]{17, 3}, new int[]{18, 4}, new int[]{32, 62}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3889i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3890j = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3892l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3893m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[][] f3894n = {new int[]{1, 25}, new int[]{6, 6}, new int[]{9, 12}, new int[]{16, 16}, new int[]{32, 1}, new int[]{36, 54}, new int[]{43, 5}, new int[]{48, 18}, new int[]{51, 24}, new int[]{52, 18}, new int[]{53, 26}, new int[]{57, 25}, new int[]{59, 2}, new int[]{66, 38}, new int[]{75, 21}, new int[]{95, 13}};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f3895o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f3896p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f3897q = {34, 204};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3898r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f3899s = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c7 c7Var = c7.this;
            c7Var.f3889i = 0;
            c7Var.f3890j = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.h2 == 1) {
                o1.x.x(pt.f9201f, 98, 1);
                u0.b.h2 = 0;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, 2, -45, 0, 0);
        }
    }

    public static int a3(int i2) {
        int i3 = i2 / 25;
        if (i3 > 10) {
            return 10;
        }
        return i3;
    }

    public static void e3(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length = bArr.length - 1;
        byte b2 = bArr[0];
        for (int i2 = 1; i2 <= length; i2++) {
            b2 = (byte) (b2 + bArr[i2]);
        }
        bArr[length] = (byte) (((byte) (b2 & 255)) ^ 255);
        z.k.q(bArr);
        a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    if ((pt.f9203g[102] & 15) > 0) {
                        c3(1);
                    }
                } else if ((pt.f9203g[102] & 15) == 0) {
                    c3(20);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (((pt.f9203g[104] >> 1) & 1) == 1) {
                        c3(16);
                    }
                } else if (((pt.f9203g[104] >> 1) & 1) == 0) {
                    c3(16);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if ((pt.f9203g[104] & 1) == 1) {
                        c3(2);
                    }
                } else if ((pt.f9203g[104] & 1) == 0) {
                    c3(2);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (((pt.f9203g[104] >> 7) & 1) == 1) {
                        c3(3);
                    }
                } else if (((pt.f9203g[104] >> 7) & 1) == 0) {
                    c3(3);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (((pt.f9203g[104] >> 6) & 1) == 1) {
                        c3(4);
                    }
                } else if (((pt.f9203g[104] >> 6) & 1) == 0) {
                    c3(4);
                }
                break;
            case 38:
                if (iArr[1] == 0) {
                    if (((pt.f9203g[105] >> 1) & 1) == 0) {
                        c3(6);
                    }
                    break;
                } else if (iArr[1] == 1 && ((pt.f9203g[105] >> 1) & 1) == 1) {
                    c3(6);
                    break;
                }
                break;
            case 39:
                if (iArr[1] != -1) {
                    c3(21);
                } else {
                    c3(20);
                }
                break;
            case 41:
                if (iArr[1] == 0) {
                    c3(10);
                } else {
                    c3(9);
                }
                break;
            case 42:
                if (iArr[1] == 0) {
                    c3(12);
                } else {
                    c3(11);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8828e = 0;
        otVar.f8832i = 0;
        otVar.f8838o = 1;
        otVar.f8840q = 1;
        int i2 = pt.f9195c;
        if (i2 == 2) {
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8830g = 0;
            otVar.f8829f = 0;
            otVar.f8828e = 1;
        } else if (i2 == 1) {
            otVar.f8830g = 1;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8829f = 0;
            otVar.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42};
        } else {
            otVar.f8830g = 0;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8829f = 1;
            otVar.f8832i = 1;
        }
        u0.c.f17381m.a(this.f3895o, 1);
        if (pt.a()) {
            st.A(l0.g0.f13093e);
            y0.g.f18089d.a(l0.g0.f13096h, 0);
            y0.g.f18090e.a(l0.g0.f13096h, 0);
            w0.e.f17810a.a(l0.g0.f13093e, 1);
            w0.e.f17814e.a(l0.g0.f13093e, 1);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        int i5;
        byte b2 = bArr[i2 + 1];
        if (b2 == 18) {
            int i6 = pt.f9195c;
            if (i6 != 1 && i6 != 4 && i6 != 5 && !o1.q0.v()) {
                byte b3 = bArr[i2 + 5];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b3 >> 5) & 1);
                    st.z0(2, (b3 >> 6) & 1);
                } else {
                    st.z0(1, (b3 >> 6) & 1);
                    st.z0(2, (b3 >> 5) & 1);
                }
                st.z0(3, (b3 >> 4) & 1);
                st.z0(4, (b3 >> 3) & 1);
                return;
            }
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
        if (b2 == 50) {
            st.z0(1032, (bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280));
            return;
        }
        if (b2 == 33) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            this.f3892l = b5 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f3894n;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f3892l;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f3891k = i7;
                    break;
                }
                i7++;
            }
            int i9 = this.f3893m;
            if (i9 != b6) {
                if ((i9 == 1 || i9 == 2) && b6 == 0) {
                    int i10 = this.f3891k;
                    if (i10 < iArr.length && i10 != 255) {
                        l0.b0.l0(iArr[i10][1], 0);
                        l0.b0.l0(this.f3894n[this.f3891k][1], 1);
                    }
                    this.f3891k = 255;
                }
                this.f3893m = b6;
                return;
            }
            return;
        }
        int i11 = 7;
        if (b2 == 34) {
            byte b7 = bArr[i2 + 2];
            byte b8 = bArr[i2 + 3];
            if (b7 != 1) {
                if (b7 == 2 && b8 != (i4 = this.f3890j)) {
                    if (b8 > i4) {
                        for (int i12 = 0; i12 < b8 - this.f3890j; i12++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b8 < i4) {
                        for (int i13 = 0; i13 < this.f3890j - b8; i13++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f3890j = b8;
                    return;
                }
                return;
            }
            int i14 = this.f3889i;
            if (b8 != i14) {
                if (b8 > i14) {
                    for (int i15 = 0; i15 < b8 - this.f3889i; i15++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (b8 < i14) {
                    for (int i16 = 0; i16 < this.f3889i - b8; i16++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                this.f3889i = b8;
                return;
            }
            return;
        }
        if (b2 == 114) {
            if (pt.a()) {
                this.f3887g = bArr[i2 + 4] & 255;
                int i17 = 0;
                while (true) {
                    iArr2 = this.f3888h;
                    if (i17 >= iArr2.length) {
                        break;
                    }
                    int i18 = this.f3887g;
                    if (i18 == iArr2[i17][0]) {
                        if (i18 == 0) {
                            break;
                        }
                        this.f3886f = i17;
                        break;
                    }
                    i17++;
                }
                if (this.f3887g != 0 && (i5 = this.f3886f) < iArr2.length) {
                    l0.b0.l0(iArr2[i5][1], 0);
                    l0.b0.l0(this.f3888h[this.f3886f][1], 1);
                }
                st.p(bArr[i2 + 6] & 255, bArr[i2 + 7] & 255, 140);
                u0.d.R2(a3(bArr[i2 + 8] & 255));
                u0.d.S2(a3(bArr[i2 + 9] & 255));
                u0.d.T2(a3(bArr[i2 + 10] & 255));
                u0.d.U2(a3(bArr[i2 + 11] & 255));
                u0.d.D2(a3(bArr[i2 + 12] & 255));
                u0.d.E2(a3(bArr[i2 + 13] & 255));
                u0.d.F2(a3(bArr[i2 + 14] & 255));
                u0.d.G2(a3(bArr[i2 + 15] & 255));
                return;
            }
            return;
        }
        if (b2 != 115) {
            return;
        }
        byte b9 = bArr[i2 + 2];
        st.z0(1014, (b9 >> 7) & 1);
        st.z0(10, (b9 >> 6) & 1);
        st.z0(16, (b9 >> 5) & 1);
        st.z0(12, (b9 >> 4) & 1);
        st.z0(13, (b9 >> 3) & 1);
        st.z0(14, (b9 >> 2) & 1);
        byte b10 = bArr[i2 + 3];
        st.z0(53, (b10 >> 7) & 1);
        st.z0(11, (b10 >> 6) & 1);
        st.z0(65, (b10 >> 4) & 1);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            byte b11 = bArr[i2 + 5];
            if (b11 == -1) {
                st.z0(27, -3);
            } else if (b11 == 0) {
                st.z0(27, -1);
            } else if (b11 != 1) {
                st.z0(27, b11 & 255);
            } else {
                st.z0(27, -2);
            }
            byte b12 = bArr[i2 + 4];
            if (b12 == -1) {
                st.z0(28, -3);
            } else if (b12 == 0) {
                st.z0(28, -1);
            } else if (b12 != 1) {
                st.z0(28, b12 & 255);
            } else {
                st.z0(28, -2);
            }
        } else {
            byte b13 = bArr[i2 + 4];
            if (b13 == -1) {
                st.z0(27, -3);
            } else if (b13 == 0) {
                st.z0(27, -1);
            } else if (b13 != 1) {
                st.z0(27, b13 & 255);
            } else {
                st.z0(27, -2);
            }
            byte b14 = bArr[i2 + 5];
            if (b14 == -1) {
                st.z0(28, -3);
            } else if (b14 == 0) {
                st.z0(28, -1);
            } else if (b14 != 1) {
                st.z0(28, b14 & 255);
            } else {
                st.z0(28, -2);
            }
        }
        byte b15 = bArr[i2 + 6];
        st.z0(20, (b15 >> 6) & 1);
        st.z0(19, (b15 >> 5) & 1);
        st.z0(18, (b15 >> 4) & 1);
        int i19 = b15 & DhcpPacket.DHCP_DOMAIN_NAME;
        if (i19 < 0) {
            i11 = 0;
        } else if (i19 <= 7) {
            i11 = i19;
        }
        st.z0(21, i11);
    }

    @Override // k0.nt
    public void W2() {
        z.c.f18179c.d(this.f3896p);
        st.r0(l0.g0.f13093e);
        y0.g.f18089d.d(l0.g0.f13096h);
        y0.g.f18090e.d(l0.g0.f13096h);
        w0.e.f17810a.d(l0.g0.f13093e);
        w0.e.f17814e.d(l0.g0.f13093e);
        u0.c.f17381m.d(this.f3895o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 106) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 49) {
            z.k.s(227, 2, -45, (byte) iArr[0], 0);
        }
        if (i2 == 50) {
            if (iArr != null && iArr.length > 0) {
                e3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f3897q[this.f3898r % 2], 37, 13, -86, 0});
                e3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f3897q[this.f3898r % 2], 37, 13, -86, 0});
                e3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f3897q[this.f3898r % 2], 37, 13, -86, 0});
                int i3 = this.f3898r + 1;
                this.f3898r = i3;
                this.f3898r = i3 % 2;
            }
            if (pt.W != 1) {
                b3(iArr[0]);
                return;
            }
            int i4 = iArr[0];
            if (i4 == 2) {
                b3(11);
                return;
            }
            if (i4 == 3) {
                b3(12);
                return;
            }
            if (i4 == 11) {
                b3(2);
                return;
            } else if (i4 != 12) {
                b3(iArr[0]);
                return;
            } else {
                b3(3);
                return;
            }
        }
        switch (i2) {
            case 0:
                b3(0);
                break;
            case 1:
                b3(1);
                break;
            case 2:
                if (pt.W != 0) {
                    b3(11);
                } else {
                    b3(2);
                }
                break;
            case 3:
                if (pt.W != 0) {
                    b3(12);
                } else {
                    b3(3);
                }
                break;
            case 4:
                b3(4);
                break;
            case 5:
                b3(5);
                break;
            case 6:
                b3(6);
                break;
            case 7:
                b3(7);
                break;
            case 8:
                b3(8);
                break;
            case 9:
                b3(9);
                break;
            case 10:
                b3(10);
                break;
            case 11:
                if (pt.W != 0) {
                    b3(2);
                } else {
                    b3(11);
                }
                break;
            case 12:
                if (pt.W != 0) {
                    b3(3);
                } else {
                    b3(12);
                }
                break;
            case 13:
                b3(13);
                break;
            case 14:
                b3(14);
                break;
            case 15:
                b3(15);
                break;
        }
    }

    @Override // o1.q
    public void b(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        if (bArr != null) {
            a.f.p().t(LogType.CANBUS, "OBD Rcv--> " + o1.b0.d(bArr, 0, bArr.length));
            int[] iArr = new int[bArr.length];
            int length = bArr.length - 1;
            for (int i5 = 0; i5 < length; i5++) {
                iArr[i5] = bArr[i5] & 255;
            }
            o1.x.B(pt.f9201f, 1052, iArr);
        }
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        if (this.f3883c + bArr.length > 1024) {
            this.f3883c = 0;
            this.f3884d = 0;
            this.f3885e = 0;
        }
        System.arraycopy(bArr, 0, this.f3882b, this.f3883c, bArr.length);
        int length2 = this.f3883c + bArr.length;
        this.f3883c = length2;
        int i6 = this.f3885e;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f3882b[1];
            int i7 = 2;
            while (true) {
                i4 = this.f3885e;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f3882b[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f3882b;
            if (b3 == bArr2[i4]) {
                d3(bArr2, 1, bArr2[2] + 2);
                this.f3884d = this.f3885e + 1;
            } else {
                this.f3884d = 2;
            }
            this.f3885e = 0;
        }
        int i8 = this.f3883c - 2;
        while (true) {
            i2 = this.f3884d;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f3882b;
            if (bArr3[i2] == 46) {
                if (this.f3885e > 512) {
                    this.f3885e = 0;
                } else {
                    int i9 = bArr3[i2 + 2] + i2 + 3;
                    this.f3885e = i9;
                    if (i9 >= this.f3883c) {
                        this.f3885e = i9 - i2;
                        break;
                    }
                    byte b4 = bArr3[i2 + 1];
                    int i10 = i2 + 2;
                    while (true) {
                        i3 = this.f3885e;
                        if (i10 >= i3) {
                            break;
                        }
                        b4 = (byte) (b4 + this.f3882b[i10]);
                        i10++;
                    }
                    byte b5 = (byte) (b4 ^ 255);
                    byte[] bArr4 = this.f3882b;
                    if (b5 == bArr4[i3]) {
                        int i11 = this.f3884d;
                        d3(bArr4, i11 + 1, bArr4[i11 + 2] + 2);
                        this.f3884d = this.f3885e;
                    } else {
                        this.f3884d++;
                    }
                    this.f3885e = 0;
                }
            }
            this.f3884d++;
        }
        if (i2 != 0) {
            int i12 = this.f3883c - i2;
            this.f3883c = i12;
            if (i12 != 0) {
                byte[] bArr5 = this.f3882b;
                System.arraycopy(bArr5, i2, bArr5, 0, i12);
            }
            this.f3884d = 0;
        }
    }

    public final void b3(int i2) {
        z.k.s(227, 2, -45, (byte) i2, 0);
        o1.l.a().postDelayed(this.f3899s, 200L);
    }

    public final void c3(int i2) {
        Z0(50, new int[]{i2}, null, null);
    }

    public void d3(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        if (bArr[i2] != 85) {
            return;
        }
        int i7 = i2 + 2;
        byte b2 = bArr[i7];
        int i8 = i2 + 3;
        byte b3 = bArr[i8];
        byte b4 = bArr[i2 + 4];
        byte b5 = bArr[i2 + 5];
        byte b6 = bArr[i2 + 6];
        byte b7 = bArr[i2 + 7];
        byte b8 = bArr[i2 + 9];
        int i9 = 0;
        st.z0(100, b2 & 255);
        st.z0(101, b3 & 255);
        st.z0(102, b4 & 255);
        st.z0(103, b5 & 255);
        st.z0(104, b6 & 255);
        st.z0(105, b7 & 255);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            b2 = bArr[i8];
            b3 = bArr[i7];
        }
        int i10 = b2 & 255;
        if (i10 == 16) {
            st.z0(27, -2);
        } else if (i10 == 80) {
            st.z0(27, -3);
        } else if (i10 < 16) {
            st.z0(27, -1);
        } else {
            st.z0(27, b2);
        }
        int i11 = b3 & 255;
        if (i11 == 16) {
            st.z0(28, -2);
        } else if (i11 == 80) {
            st.z0(28, -3);
        } else if (i11 < 16) {
            st.z0(28, -1);
        } else {
            st.z0(28, b3);
        }
        st.z0(21, b4 & DhcpPacket.DHCP_DOMAIN_NAME);
        switch ((b4 >> 4) & 15) {
            case 1:
                i4 = 1;
                i5 = 0;
                i6 = 0;
                break;
            case 2:
                i4 = 1;
                i6 = 1;
                i5 = 0;
                break;
            case 3:
                i6 = 1;
                i5 = 0;
                i4 = 0;
                break;
            case 4:
                i5 = 1;
                i6 = 1;
                i4 = 0;
                break;
            case 5:
                i5 = 1;
                i4 = 1;
                i6 = 0;
                break;
            case 6:
                i5 = 1;
                i4 = 0;
                i6 = i4;
                break;
            case 7:
                i5 = 1;
                i4 = i5;
                i6 = i4;
                break;
            default:
                i5 = 0;
                i4 = i5;
                i6 = i4;
                break;
        }
        st.z0(18, i5);
        st.z0(19, i4);
        st.z0(20, i6);
        st.z0(13, b6 & 1);
        st.z0(11, (b6 >> 1) & 1);
        st.z0(14, (b6 >> 2) & 1);
        st.z0(65, (b6 >> 5) & 1);
        st.z0(12, (b7 >> 0) & 3);
        int i12 = b8 * 10;
        if (i12 < 400) {
            i9 = 1000 - (400 - i12);
        } else if (i12 >= 400 && i12 <= 1250) {
            i9 = (i12 + 1000) - 400;
        }
        if (i9 > 600) {
            u0.d.A3(i9);
        }
    }
}
