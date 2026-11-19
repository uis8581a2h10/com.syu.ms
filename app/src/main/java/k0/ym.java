package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ym extends nt implements o1.q {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12632f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f12628b = new byte[1024];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12629c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12630d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12631e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12633g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[][] f12634h = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f12635i = {34, 204};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12636j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f12637k = {34, 204};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12638l = 0;

    public static void c3(byte[] bArr) {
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
        otVar.f8838o = 0;
        u0.c.f17381m.a(l0.c0.f13064n, 1);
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
            this.f12633g = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f12634h;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f12633g;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f12632f = i7;
                    break;
                }
                i7++;
            }
            if (this.f12633g == 5) {
                if ((b4 & 255) == 1) {
                    int i9 = h0.c.E;
                    if (i9 != 3 && i9 != 5) {
                        l0.b0.l0(18, 0);
                        l0.b0.l0(18, 1);
                        return;
                    } else {
                        l0.b0.l0(26, 0);
                        l0.b0.l0(26, 1);
                    }
                }
                return;
            }
            int i10 = b4 & 255;
            if (i10 == 1) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                if (i10 == 0) {
                    int i11 = this.f12632f;
                    if (i11 < iArr.length && i11 != 255) {
                        l0.b0.l0(iArr[i11][1], 1);
                    }
                    this.f12632f = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 38) {
            st.i(bArr[i2 + 3], bArr[i2 + 2], false, 5560);
            return;
        }
        if (b2 == 85) {
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                int i12 = i2 + 2;
                if ((bArr[i12] & 255) < 10) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, bArr[i12] & 255);
                }
                int i13 = i2 + 3;
                if ((bArr[i13] & 255) < 10) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, bArr[i13] & 255);
                }
            } else {
                int i14 = i2 + 2;
                if ((bArr[i14] & 255) < 10) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, bArr[i14] & 255);
                }
                int i15 = i2 + 3;
                if ((bArr[i15] & 255) < 10) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, bArr[i15] & 255);
                }
            }
            int i16 = i2 + 4;
            int i17 = (bArr[i16] >> 4) & 15;
            if (i17 != 1) {
                if (i17 == 2) {
                    i4 = 0;
                    i6 = 1;
                } else if (i17 == 3) {
                    i4 = 0;
                    i6 = 0;
                    i5 = 1;
                } else if (i17 == 4) {
                    i6 = 0;
                    i4 = 1;
                    i5 = 1;
                } else if (i17 != 6) {
                    i4 = 0;
                    i6 = 0;
                } else {
                    i6 = 0;
                    i5 = 0;
                    i4 = 1;
                }
                i5 = i6;
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 1;
            }
            st.z0(18, i4);
            st.z0(19, i6);
            st.z0(20, i5);
            st.z0(21, (bArr[i16] >> 0) & 15);
            int i18 = i2 + 5;
            st.z0(29, (bArr[i18] >> 0) & 3);
            st.z0(30, (bArr[i18] >> 4) & 3);
            int i19 = i2 + 6;
            st.z0(13, (bArr[i19] >> 0) & 1);
            st.z0(11, (bArr[i19] >> 1) & 1);
            st.z0(14, (bArr[i19] >> 2) & 1);
            st.z0(15, (bArr[i19] >> 5) & 1);
            st.z0(16, (bArr[i19] >> 6) & 1);
            st.z0(12, (bArr[i2 + 7] >> 0) & 3);
            u0.d.A3(((bArr[i2 + 9] & 255) * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            return;
        }
        if (b2 == 125) {
            if ((bArr[i2 + 2] & 255) != 1) {
                return;
            }
            int i20 = i2 + 3;
            l0.c0.a((bArr[i20] >> 3) & 1, (bArr[i20] >> 4) & 1, 0);
            o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i20] & 255}, null, null);
            return;
        }
        if (b2 == 87) {
            st.M("OD-23-05-20" + ((int) bArr[i2 + 4]) + "_" + ((int) bArr[i2 + 5]) + "_" + ((int) bArr[i2 + 6]) + "_V" + ((int) bArr[i2 + 7]));
            return;
        }
        if (b2 == 88) {
            int i21 = i2 + 2;
            st.z0(99, (bArr[i21] >> 4) & 1);
            st.z0(100, (bArr[i21] >> 5) & 1);
            st.z0(101, (bArr[i21] >> 6) & 1);
            return;
        }
        switch (b2) {
            case 34:
                u0.d.R2(l0.c0.u1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.u1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.u1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.u1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i22 = i2 + 2;
                int i23 = bArr[i22] & 255;
                int i24 = i2 + 3;
                int i25 = bArr[i24] & 255;
                int i26 = i2 + 4;
                int i27 = bArr[i26] & 255;
                int i28 = i2 + 5;
                int i29 = bArr[i28] & 255;
                if (i23 == 0 && i25 == 0 && i27 == 0 && i29 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i23 || l0.c0.f13058h != i25 || l0.c0.f13059i != i27 || l0.c0.f13060j != i29) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i23;
                l0.c0.f13058h = i25;
                l0.c0.f13059i = i27;
                l0.c0.f13060j = i29;
                u0.d.D2(l0.c0.u1(bArr[i22] & 255));
                u0.d.E2(l0.c0.u1(bArr[i24] & 255));
                u0.d.F2(l0.c0.u1(bArr[i26] & 255));
                u0.d.G2(l0.c0.u1(bArr[i28] & 255));
                break;
            case 36:
                byte b5 = bArr[i2 + 2];
                if (!SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 0) & 1);
                    st.z0(2, (b5 >> 1) & 1);
                } else {
                    st.z0(1, (b5 >> 1) & 1);
                    st.z0(2, (b5 >> 0) & 1);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 102) {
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
            b3(iArr[0]);
        }
    }

    public final void a3(int i2) {
        z.k.s(227, 51, 5, i2, this.f12635i[this.f12636j % 2], 37, 0, 170);
        z.k.s(227, 51, 5, i2, this.f12635i[this.f12636j % 2], 37, 0, 170);
        z.k.s(227, 51, 5, i2, this.f12635i[this.f12636j % 2], 37, 0, 170);
        byte b2 = (byte) i2;
        c3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, b2, (byte) this.f12635i[this.f12636j % 2], 37, 0, -86, 0});
        c3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, b2, (byte) this.f12635i[this.f12636j % 2], 37, 0, -86, 0});
        c3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, b2, (byte) this.f12635i[this.f12636j % 2], 37, 0, -86, 0});
        int i3 = this.f12636j + 1;
        this.f12636j = i3;
        this.f12636j = i3 % 2;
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
        if (this.f12629c + bArr.length > 1024) {
            this.f12629c = 0;
            this.f12630d = 0;
            this.f12631e = 0;
        }
        System.arraycopy(bArr, 0, this.f12628b, this.f12629c, bArr.length);
        int length2 = this.f12629c + bArr.length;
        this.f12629c = length2;
        int i6 = this.f12631e;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f12628b[1];
            int i7 = 2;
            while (true) {
                i4 = this.f12631e;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f12628b[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f12628b;
            if (b3 == bArr2[i4]) {
                U2(bArr2, 1, i4 - 1);
                z.a.f18154i.i(new byte[]{-1});
                this.f12630d = this.f12631e + 1;
            } else {
                this.f12630d = 1;
            }
            this.f12631e = 0;
        }
        int i8 = this.f12629c - 2;
        while (true) {
            i2 = this.f12630d;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f12628b;
            if (bArr3[i2] == 46) {
                int i9 = bArr3[i2 + 2] & 255;
                this.f12631e = i9;
                int i10 = i9 + i2 + 3;
                this.f12631e = i10;
                if (i10 >= this.f12629c) {
                    this.f12631e = i10 - i2;
                    break;
                }
                byte b4 = bArr3[i2 + 1];
                int i11 = i2 + 2;
                while (true) {
                    i3 = this.f12631e;
                    if (i11 >= i3) {
                        break;
                    }
                    b4 = (byte) (b4 + this.f12628b[i11]);
                    i11++;
                }
                byte b5 = (byte) (b4 ^ 255);
                byte[] bArr4 = this.f12628b;
                if (b5 == bArr4[i3]) {
                    int i12 = this.f12630d;
                    U2(bArr4, i12 + 1, (i3 - i12) - 1);
                    z.a.f18154i.i(new byte[]{-1});
                    this.f12630d = this.f12631e;
                } else {
                    this.f12630d++;
                }
                this.f12631e = 0;
            }
            this.f12630d++;
        }
        if (i2 != 0) {
            int i13 = this.f12629c - i2;
            this.f12629c = i13;
            if (i13 != 0) {
                byte[] bArr5 = this.f12628b;
                System.arraycopy(bArr5, i2, bArr5, 0, i13);
            }
            this.f12630d = 0;
        }
    }

    public final void b3(int i2) {
        z.k.s(227, 52, 5, i2, this.f12637k[this.f12638l % 2], 37, 0, 170);
        z.k.s(227, 52, 5, i2, this.f12637k[this.f12638l % 2], 37, 0, 170);
        z.k.s(227, 52, 5, i2, this.f12637k[this.f12638l % 2], 37, 0, 170);
        byte b2 = (byte) i2;
        c3(new byte[]{46, 52, 5, b2, (byte) this.f12635i[this.f12638l % 2], 37, 0, -86, 0});
        c3(new byte[]{46, 52, 5, b2, (byte) this.f12635i[this.f12638l % 2], 37, 0, -86, 0});
        c3(new byte[]{46, 52, 5, b2, (byte) this.f12635i[this.f12638l % 2], 37, 0, -86, 0});
        int i3 = this.f12638l + 1;
        this.f12638l = i3;
        this.f12638l = i3 % 2;
    }
}
