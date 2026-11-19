package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class cf extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4053c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4054d = {new int[]{18, 67}, new int[]{19, 68}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 12}, new int[]{23, 13}, new int[]{80, 18}, new int[]{81, 26}, new int[]{82, 2}, new int[]{83, 5}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f4055e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4056f = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.u();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            cf.this.b3(h0.c.f2498h);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        l0.b0.b(this.f4055e);
        w0.e.f17810a.a(this.f4055e, 1);
        u0.c.f17369a.a(this.f4055e, 1);
        u0.c.f17387s.a(this.f4055e, 1);
        u0.c.f17388t.a(this.f4055e, 1);
        h0.d.f2525c.a(this.f4056f, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4 = bArr[i2] & 255;
        if (i4 == 1) {
            byte b2 = bArr[i2 + 2];
            byte b3 = bArr[i2 + 3];
            this.f4053c = b2 & 255;
            int i5 = 0;
            while (true) {
                iArr = this.f4054d;
                if (i5 >= iArr.length) {
                    break;
                }
                int i6 = this.f4053c;
                if (i6 == iArr[i5][0]) {
                    if (i6 == 0) {
                        break;
                    }
                    this.f4052b = i5;
                    break;
                }
                i5++;
            }
            int i7 = b3 & 255;
            if (i7 == 1) {
                if (i5 < iArr.length) {
                    l0.b0.l0(iArr[i5][1], 0);
                    return;
                }
                return;
            } else {
                if (i7 == 0) {
                    int i8 = this.f4052b;
                    if (i8 < iArr.length && i8 != 255) {
                        l0.b0.l0(iArr[i8][1], 1);
                    }
                    this.f4052b = 255;
                }
                return;
            }
        }
        switch (i4) {
            case 33:
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                int i9 = i2 + 4;
                byte b6 = bArr[i9];
                int i10 = i2 + 5;
                byte b7 = bArr[i10];
                byte b8 = bArr[i2 + 6];
                st.z0(10, (b4 >> 7) & 1);
                st.z0(11, (b4 >> 6) & 1);
                st.z0(12, (b4 >> 5) & 1);
                st.z0(13, (b4 >> 4) & 1);
                st.z0(16, (b4 >> 3) & 1);
                st.z0(62, (b4 >> 2) & 1);
                st.z0(38, (b4 >> 1) & 1);
                st.z0(65, (b4 >> 0) & 1);
                st.z0(18, (b5 >> 7) & 1);
                st.z0(19, (b5 >> 6) & 1);
                st.z0(20, (b5 >> 5) & 1);
                st.z0(21, b5 & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(80, (b8 >> 7) & 1);
                int i11 = b6;
                int i12 = b7;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i11 = bArr[i10] & 255;
                    i12 = bArr[i9] & 255;
                }
                int i13 = i11 & 255;
                if (i13 == 0) {
                    st.z0(27, -2);
                } else if (i13 == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i13);
                }
                int i14 = i12 & 255;
                if (i14 == 0) {
                    st.z0(28, -2);
                } else if (i14 != 255) {
                    st.z0(28, i14);
                } else {
                    st.z0(28, -3);
                }
                break;
            case 34:
                byte b9 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b9 >> 0) & 1);
                    st.z0(1, (b9 >> 1) & 1);
                } else {
                    st.z0(2, (b9 >> 1) & 1);
                    st.z0(1, (b9 >> 0) & 1);
                }
                st.z0(4, (b9 >> 3) & 1);
                st.z0(3, (b9 >> 2) & 1);
                st.z0(0, (b9 >> 5) & 1);
                st.z0(5, (b9 >> 4) & 1);
                break;
            case 35:
                u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
            case 36:
                int i15 = i2 + 2;
                if ((bArr[i15] & 128) == 0) {
                    st.j(bArr[i15], 0, 0, 50);
                } else {
                    st.m(bArr[i15], 0, 128, true, 50);
                }
                break;
            case 37:
                u0.d.D2(l0.c0.E0(bArr[i2 + 2] & 255));
                u0.d.E2(l0.c0.E0(bArr[i2 + 3] & 255));
                u0.d.F2(l0.c0.E0(bArr[i2 + 4] & 255));
                u0.d.G2(l0.c0.E0(bArr[i2 + 5] & 255));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        l0.b0.p0(this.f4055e);
        w0.e.f17810a.d(this.f4055e);
        u0.c.f17369a.d(this.f4055e);
        u0.c.f17387s.d(this.f4055e);
        u0.c.f17388t.d(this.f4055e);
        h0.d.f2525c.d(this.f4056f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    public final void b3(String str) {
        if (str == null) {
            return;
        }
        int length = str.length() <= 13 ? str.length() : 13;
        int i2 = length + 4;
        int[] iArr = new int[i2];
        iArr[0] = -29;
        iArr[1] = -125;
        iArr[2] = (byte) (length + 1);
        iArr[3] = (byte) (length | 16);
        for (int i3 = 4; i3 < i2; i3++) {
            iArr[i3] = (byte) (str.charAt(i3 - 4) & 255);
        }
        z.k.s(iArr);
    }
}
