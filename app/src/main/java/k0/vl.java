package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class vl extends nt implements o1.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11366c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f11367d = {new int[]{2, 13}, new int[]{3, 2}, new int[]{4, 7}, new int[]{5, 8}, new int[]{6, 12}, new int[]{8, 3}, new int[]{9, 4}, new int[]{10, 29}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f11368e = new byte[1024];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11369f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11370g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11371h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11372i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f11373j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f11374k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f11375l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11376m = -1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(vl.this.f11374k);
            vl.this.f11372i = 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            vl vlVar = vl.this;
            int i2 = vlVar.f11372i - 1;
            vlVar.f11372i = i2;
            if (i2 <= 0) {
                l0.b0.p0(vlVar.f11374k);
                vl.this.f11372i = 5;
            } else {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 144, 1, 48);
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.K();
        }
    }

    public static void b3(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length = bArr.length - 1;
        byte b2 = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            b2 = (byte) (b2 + bArr[i2]);
        }
        bArr[length] = (byte) (b2 ^ 255);
        z.k.q(bArr);
        a.f.p().t(LogType.CANBUS, "OBD Write--> " + o1.b0.d(bArr, 0, bArr.length));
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
        otVar.f8835l = 0;
        otVar.f8830g = 1;
        otVar.f8840q = 1;
        otVar.f8838o = 0;
        u0.c.f17381m.a(this.f11373j, 1);
        w0.e.f17810a.a(this.f11375l, 1);
        w0.e.f17814e.a(this.f11375l, 1);
        u0.c.f17388t.a(this.f11375l, 1);
        u0.c.f17387s.a(this.f11375l, 1);
        u0.c.f17369a.a(this.f11375l, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2 = bArr[i2];
        if (b2 == 29) {
            int i8 = i2 + 2;
            int i9 = bArr[i8] & 255;
            int i10 = i2 + 3;
            int i11 = bArr[i10] & 255;
            int i12 = i2 + 4;
            int i13 = bArr[i12] & 255;
            int i14 = i2 + 5;
            int i15 = bArr[i14] & 255;
            if (i9 == 0 && i11 == 0 && i13 == 0 && i15 == 0) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i9 || l0.c0.f13058h != i11 || l0.c0.f13059i != i13 || l0.c0.f13060j != i15) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i9;
            l0.c0.f13058h = i11;
            l0.c0.f13059i = i13;
            l0.c0.f13060j = i15;
            u0.d.D2(l0.c0.K1(bArr[i8] & 255));
            u0.d.E2(l0.c0.K1(bArr[i10] & 255));
            u0.d.F2(l0.c0.K1(bArr[i12] & 255));
            u0.d.G2(l0.c0.K1(bArr[i14] & 255));
            return;
        }
        if (b2 == 30) {
            u0.d.R2(l0.c0.K1(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.K1(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.K1(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.K1(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 == 35) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f11366c = b3 & 255;
            int i16 = 0;
            while (true) {
                iArr = this.f11367d;
                if (i16 >= iArr.length) {
                    break;
                }
                int i17 = this.f11366c;
                if (i17 == iArr[i16][0]) {
                    if (i17 == 0) {
                        break;
                    }
                    this.f11365b = i16;
                    break;
                }
                i16++;
            }
            int i18 = b4 & 255;
            if (i18 == 1) {
                if (i16 < iArr.length) {
                    l0.b0.l0(iArr[i16][1], 0);
                    return;
                }
                return;
            } else {
                if (i18 == 0) {
                    int i19 = this.f11365b;
                    if (i19 < iArr.length) {
                        i4 = 255;
                        if (i19 != 255) {
                            l0.b0.l0(iArr[i19][1], 1);
                        }
                    } else {
                        i4 = 255;
                    }
                    this.f11365b = i4;
                    return;
                }
                return;
            }
        }
        if (b2 == 36) {
            byte b5 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b5 >> 7) & 1);
                st.z0(2, (b5 >> 6) & 1);
            } else {
                st.z0(1, (b5 >> 6) & 1);
                st.z0(2, (b5 >> 7) & 1);
            }
            st.z0(3, (b5 >> 4) & 1);
            st.z0(4, (b5 >> 5) & 1);
            st.z0(5, (b5 >> 3) & 1);
            st.z0(0, (b5 >> 2) & 1);
            return;
        }
        if (b2 == 41) {
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 12300);
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 != 85) {
            return;
        }
        int i20 = i2 + 2;
        int i21 = bArr[i20] & 255;
        int i22 = i2 + 3;
        int i23 = bArr[i22] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i21 = bArr[i22] & 255;
            i23 = bArr[i20] & 255;
        }
        if (i21 == 16) {
            st.z0(27, -2);
        } else if (i21 == 80) {
            st.z0(27, -3);
        } else if (i21 <= 16 || i21 >= 80) {
            st.z0(27, -1);
        } else {
            st.z0(27, i21);
        }
        if (i23 == 16) {
            st.z0(28, -2);
        } else if (i23 == 80) {
            st.z0(28, -3);
        } else if (i23 <= 16 || i23 >= 80) {
            st.z0(28, -1);
        } else {
            st.z0(28, i23);
        }
        int i24 = i2 + 4;
        st.z0(21, (bArr[i24] >> 0) & 15);
        switch ((bArr[i24] >> 4) & 15) {
            case 1:
                i5 = 0;
                i6 = 0;
                i7 = 1;
                break;
            case 2:
                i5 = 0;
                i7 = 1;
                i6 = i7;
                break;
            case 3:
                i5 = 0;
                i7 = 0;
                i6 = 1;
                break;
            case 4:
                i7 = 0;
                i5 = 1;
                i6 = 1;
                break;
            case 5:
                i6 = 0;
                i5 = 1;
                i7 = 1;
                break;
            case 6:
                i7 = 0;
                i6 = 0;
                i5 = 1;
                break;
            case 7:
                i5 = 1;
                i7 = i5;
                i6 = i7;
                break;
            default:
                i5 = 0;
                i7 = i5;
                i6 = i7;
                break;
        }
        st.z0(18, i5);
        st.z0(19, i7);
        st.z0(20, i6);
        int i25 = i2 + 5;
        st.z0(29, (bArr[i25] >> 0) & 3);
        st.z0(30, (bArr[i25] >> 4) & 3);
        int i26 = i2 + 6;
        st.z0(13, (bArr[i26] >> 0) & 1);
        st.z0(11, (bArr[i26] >> 1) & 1);
        st.z0(14, (bArr[i26] >> 2) & 1);
        st.z0(15, (bArr[i26] >> 7) & 1);
        st.z0(16, (bArr[i26] >> 6) & 1);
        st.z0(53, (bArr[i26] >> 4) & 1);
        st.z0(12, (bArr[i2 + 7] >> 0) & 3);
        int i27 = bArr[i2 + 9] & 255;
        if (i27 == 255) {
            u0.d.A3(0);
        } else {
            u0.d.A3((i27 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f11373j);
        l0.b0.p0(this.f11374k);
        w0.e.f17810a.d(this.f11375l);
        w0.e.f17814e.d(this.f11375l);
        u0.c.f17388t.d(this.f11375l);
        u0.c.f17387s.d(this.f11375l);
        u0.c.f17369a.d(this.f11375l);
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
        if (i2 == 0) {
            a3(iArr[0]);
        } else {
            if (i2 != 1) {
                return;
            }
            z.k.s(227, 144, 1, iArr[0]);
        }
    }

    public final void a3(int i2) {
        int i3 = (this.f11376m + 1) % 2;
        this.f11376m = i3;
        int[] iArr = new int[8];
        iArr[0] = 227;
        iArr[1] = 51;
        iArr[2] = 5;
        byte b2 = (byte) i2;
        iArr[3] = b2;
        iArr[4] = i3 == 0 ? 34 : 204;
        iArr[5] = 37;
        iArr[6] = 0;
        iArr[7] = 170;
        z.k.s(iArr);
        int[] iArr2 = new int[8];
        iArr2[0] = 227;
        iArr2[1] = 51;
        iArr2[2] = 5;
        iArr2[3] = b2;
        iArr2[4] = this.f11376m == 0 ? 34 : 204;
        iArr2[5] = 37;
        iArr2[6] = 0;
        iArr2[7] = 170;
        z.k.s(iArr2);
        int[] iArr3 = new int[8];
        iArr3[0] = 227;
        iArr3[1] = 51;
        iArr3[2] = 5;
        iArr3[3] = b2;
        iArr3[4] = this.f11376m == 0 ? 34 : 204;
        iArr3[5] = 37;
        iArr3[6] = 0;
        iArr3[7] = 170;
        z.k.s(iArr3);
        byte[] bArr = new byte[9];
        bArr[0] = 46;
        bArr[1] = DhcpPacket.DHCP_LEASE_TIME;
        bArr[2] = 5;
        bArr[3] = b2;
        bArr[4] = (byte) (this.f11376m == 0 ? 34 : 204);
        bArr[5] = 37;
        bArr[6] = 0;
        bArr[7] = -86;
        bArr[8] = 0;
        b3(bArr);
        byte[] bArr2 = new byte[9];
        bArr2[0] = 46;
        bArr2[1] = DhcpPacket.DHCP_LEASE_TIME;
        bArr2[2] = 5;
        bArr2[3] = b2;
        bArr2[4] = (byte) (this.f11376m == 0 ? 34 : 204);
        bArr2[5] = 37;
        bArr2[6] = 0;
        bArr2[7] = -86;
        bArr2[8] = 0;
        b3(bArr2);
        byte[] bArr3 = new byte[9];
        bArr3[0] = 46;
        bArr3[1] = DhcpPacket.DHCP_LEASE_TIME;
        bArr3[2] = 5;
        bArr3[3] = b2;
        bArr3[4] = (byte) (this.f11376m == 0 ? 34 : 204);
        bArr3[5] = 37;
        bArr3[6] = 0;
        bArr3[7] = -86;
        bArr3[8] = 0;
        b3(bArr3);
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
            a.i.a0(100L);
            return;
        }
        if (this.f11369f + bArr.length > 1024) {
            this.f11369f = 0;
            this.f11370g = 0;
            this.f11371h = 0;
        }
        System.arraycopy(bArr, 0, this.f11368e, this.f11369f, bArr.length);
        int length2 = this.f11369f + bArr.length;
        this.f11369f = length2;
        int i6 = this.f11371h;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f11368e[1];
            int i7 = 2;
            while (true) {
                i4 = this.f11371h;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f11368e[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f11368e;
            if (b3 == bArr2[i4]) {
                U2(bArr2, 1, i4 - 1);
                z.a.f18154i.i(new byte[]{-1});
                this.f11370g = this.f11371h + 1;
            } else {
                this.f11370g = 1;
            }
            this.f11371h = 0;
        }
        int i8 = this.f11369f - 2;
        while (true) {
            i2 = this.f11370g;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f11368e;
            if (bArr3[i2] == 46) {
                int i9 = bArr3[i2 + 2] & 255;
                this.f11371h = i9;
                int i10 = i9 + i2 + 3;
                this.f11371h = i10;
                if (i10 >= this.f11369f) {
                    this.f11371h = i10 - i2;
                    break;
                }
                byte b4 = bArr3[i2 + 1];
                int i11 = i2 + 2;
                while (true) {
                    i3 = this.f11371h;
                    if (i11 >= i3) {
                        break;
                    }
                    b4 = (byte) (b4 + this.f11368e[i11]);
                    i11++;
                }
                byte b5 = (byte) (b4 ^ 255);
                byte[] bArr4 = this.f11368e;
                if (b5 == bArr4[i3]) {
                    int i12 = this.f11370g;
                    U2(bArr4, i12 + 1, (i3 - i12) - 1);
                    z.a.f18154i.i(new byte[]{-1});
                    this.f11370g = this.f11371h;
                } else {
                    this.f11370g++;
                }
                this.f11371h = 0;
            }
            this.f11370g++;
        }
        if (i2 != 0) {
            int i13 = this.f11369f - i2;
            this.f11369f = i13;
            if (i13 != 0) {
                byte[] bArr5 = this.f11368e;
                System.arraycopy(bArr5, i2, bArr5, 0, i13);
            }
            this.f11370g = 0;
        }
    }
}
