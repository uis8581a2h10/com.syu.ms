package k0;

import android.net.dhcp.DhcpPacket;
import android.os.Process;
import android.os.SystemProperties;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class o3 extends nt implements o1.q {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f8539t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8543e = 255;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f8544f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 12}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{13, 3}, new int[]{14, 4}, new int[]{15, 29}, new int[]{16, 6}, new int[]{129, 0}, new int[]{130, 3}, new int[]{131, 4}, new int[]{134, 6}, new int[]{135, 21}, new int[]{137, 12}, new int[]{151, 34}, new int[]{152, 35}, new int[]{153, 32}, new int[]{154, 33}, new int[]{160, 1}, new int[]{164, 54}, new int[]{168, 18}, new int[]{170, 29}, new int[]{172, 2}, new int[]{175, 5}, new int[]{179, 24}, new int[]{180, 18}, new int[]{181, 26}, new int[]{183, 55}, new int[]{191, 5}, new int[]{194, 38}, new int[]{195, 12}, new int[]{197, 7}, new int[]{198, 8}, new int[]{199, 18}, new int[]{200, 26}, new int[]{201, 21}, new int[]{202, 55}, new int[]{203, 1}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o1.g0 f8545g = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8546h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8547i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8548j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f8549k = new byte[1024];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8550l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f8551m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f8552n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte f8553o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f8554p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8555q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int[] f8556r = {34, 204};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8557s = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o3 o3Var = o3.this;
            o3Var.f8547i = 0;
            o3Var.f8548j = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 3, -75, (byte) time.hour, (byte) time.minute, (byte) time.second);
        }
    }

    public static int a3(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 15 : 8;
        }
        return 4;
    }

    public static int b3(int i2) {
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 2;
        }
        if (i2 == 3) {
            return 4;
        }
        if (i2 != 4) {
            return i2 != 5 ? 15 : 8;
        }
        return 6;
    }

    public static int c3(int i2) {
        switch (i2) {
            case 1:
                return 0;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 9;
            default:
                return 15;
        }
    }

    public static void d3(int i2) {
        int i3;
        int i4 = i2 & 255;
        if (i4 != 255) {
            int i5 = i4 / 2;
            int i6 = i4 % 2;
            if (i4 < 40) {
                i3 = (1000 - ((i6 > 0 ? (40 - i5) - 1 : 40 - i5) * 10)) - (i6 * 5);
            } else {
                i3 = ((i5 - 40) * 10) + 1000 + (i6 * 5);
            }
        } else {
            i3 = 0;
        }
        if (i3 > 600) {
            u0.d.A3(i3);
        }
    }

    public static void f3(byte[] bArr) {
        if (bArr == null || bArr.length <= 2) {
            return;
        }
        int length = bArr.length - 1;
        byte b2 = 0;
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
    public void S2() {
        int i2;
        int i3 = pt.f9195c;
        if (i3 == 3) {
            i2 = 1;
            ot otVar = this.f8513a;
            otVar.f8824a = new String[]{"com.syu.canbus"};
            otVar.f8828e = 1;
            otVar.f8829f = 1;
            otVar.f8830g = 1;
            otVar.f8832i = 1;
        } else if (i3 == 4 || i3 == 5) {
            if (App.c().getResources().getConfiguration().orientation == 1) {
                this.f8513a.f8824a = new String[]{"com.syu.canbus"};
            } else {
                this.f8513a.f8824a = null;
            }
            ot otVar2 = this.f8513a;
            otVar2.f8828e = 1;
            otVar2.f8829f = 0;
            otVar2.f8830g = 1;
            otVar2.f8832i = 0;
            f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 0, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
            f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 0, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
            f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 0, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
            i2 = 1;
            int i4 = this.f8557s + 1;
            this.f8557s = i4;
            this.f8557s = i4 % 2;
        } else {
            ot otVar3 = this.f8513a;
            otVar3.f8824a = null;
            otVar3.f8828e = 0;
            otVar3.f8829f = 1;
            otVar3.f8830g = 1;
            i2 = 1;
        }
        this.f8545g.a();
        st.A(this.f8555q);
        u0.c.f17381m.a(this.f8554p, i2);
    }

    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0121  */
    /* JADX WARN: Code duplicated, block: B:58:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x014a  */
    /* JADX WARN: Code duplicated, block: B:64:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x015d  */
    /* JADX WARN: Code duplicated, block: B:66:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0173  */
    /* JADX WARN: Code duplicated, block: B:70:0x0183  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int[][] iArr;
        int[][] iArr2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        byte b2;
        byte b3;
        byte b4 = bArr[i2 + 1];
        if (b4 == -24) {
            int i13 = (bArr[i2 + 3] & 255) - 1;
            if (i13 < 0) {
                i13 = 0;
            } else if (i13 > 2) {
                i13 = 2;
            }
            st.z0(Process.MEDIA_UID, i13);
            if ((bArr[i2 + 2] & 255) != 0) {
                if (o1.u.T(a.b.O)) {
                    return;
                }
                st.t();
                return;
            } else {
                if (o1.u.T(a.b.O)) {
                    st.f();
                    return;
                }
                return;
            }
        }
        if (b4 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b4 == 65) {
            u0.d.R2(a3(bArr[i2 + 2] & 255));
            u0.d.S2(c3(bArr[i2 + 3] & 255));
            u0.d.T2(c3(bArr[i2 + 4] & 255));
            u0.d.U2(a3(bArr[i2 + 5] & 255));
            int i14 = i2 + 6;
            u0.d.D2(a3(bArr[i14] & 255));
            int i15 = i2 + 7;
            u0.d.E2(b3(bArr[i15] & 255));
            int i16 = i2 + 8;
            u0.d.F2(b3(bArr[i16] & 255));
            int i17 = i2 + 9;
            u0.d.G2(a3(255 & bArr[i17]));
            if (bArr[i14] == 0 && bArr[i15] == 0 && bArr[i16] == 0 && bArr[i17] == 0) {
                u0.d.C2(0);
                return;
            } else {
                if (u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                    return;
                }
                return;
            }
        }
        if (b4 == 85) {
            int i18 = pt.f9195c;
            if (i18 == 4 || i18 == 5) {
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    int i19 = i2 + 2;
                    int i20 = bArr[i19] & 255;
                    if (i20 == 16) {
                        st.z0(28, -3);
                    } else if (i20 != 80) {
                        st.z0(28, ((66 - bArr[i19]) & 255) + 34);
                    } else {
                        st.z0(28, -2);
                    }
                    int i21 = i2 + 3;
                    int i22 = bArr[i21] & 255;
                    if (i22 == 16) {
                        st.z0(27, -2);
                    } else if (i22 != 80) {
                        st.z0(27, bArr[i21] & 255);
                    } else {
                        st.z0(27, -3);
                    }
                } else {
                    int i23 = i2 + 2;
                    int i24 = bArr[i23] & 255;
                    if (i24 == 16) {
                        st.z0(27, -2);
                    } else if (i24 != 80) {
                        st.z0(27, bArr[i23] & 255);
                    } else {
                        st.z0(27, -3);
                    }
                    int i25 = i2 + 3;
                    int i26 = bArr[i25] & 255;
                    if (i26 == 16) {
                        st.z0(28, -2);
                    } else if (i26 != 80) {
                        st.z0(28, bArr[i25] & 255);
                    } else {
                        st.z0(28, -3);
                    }
                }
                int i27 = i2 + 4;
                st.z0(21, bArr[i27] & DhcpPacket.DHCP_DOMAIN_NAME);
                int i28 = (bArr[i27] >> 4) & 15;
                if (i28 != 1) {
                    if (i28 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i28 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i28 == 4) {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    } else if (i28 != 6) {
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
                st.z0(77, (bArr[i27] >> 4) & 15);
                int i29 = i2 + 5;
                st.z0(29, (bArr[i29] >> 0) & 3);
                st.z0(30, (bArr[i29] >> 2) & 3);
                st.z0(31, (bArr[i29] >> 4) & 3);
                st.z0(32, (bArr[i29] >> 6) & 3);
                int i30 = i2 + 6;
                st.z0(13, (bArr[i30] >> 0) & 1);
                st.z0(11, (bArr[i30] >> 1) & 1);
                if (((bArr[i30] >> 2) & 1) == 1) {
                    st.z0(14, 0);
                } else {
                    st.z0(14, 1);
                }
                st.z0(65, (bArr[i30] >> 5) & 1);
                st.z0(16, (bArr[i30] >> 6) & 1);
                st.z0(12, (bArr[i2 + 7] >> 0) & 3);
                return;
            }
            return;
        }
        if (b4 == 17) {
            if (pt.a()) {
                byte b5 = bArr[i2 + 4];
                byte b6 = bArr[i2 + 5];
                this.f8541c = b5 & 255;
                int i31 = 0;
                while (true) {
                    iArr = this.f8544f;
                    if (i31 >= iArr.length) {
                        break;
                    }
                    int i32 = this.f8541c;
                    if (i32 == iArr[i31][0]) {
                        if (i32 == 0) {
                            break;
                        }
                        this.f8540b = i31;
                        break;
                    }
                    i31++;
                }
                if ((b6 & 255) == 0) {
                    int i33 = this.f8540b;
                    if (i33 < iArr.length && i33 != 255) {
                        l0.b0.l0(iArr[i33][1], 1);
                    }
                    this.f8540b = 255;
                } else if (i31 < iArr.length) {
                    l0.b0.l0(iArr[i31][1], 0);
                }
                st.i(bArr[i2 + 9], bArr[i2 + 8], true, 540);
                return;
            }
            return;
        }
        if (b4 == 18) {
            byte b7 = bArr[i2 + 4];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b7 >> 6) & 1);
                st.z0(2, (b7 >> 7) & 1);
            } else {
                st.z0(1, (b7 >> 7) & 1);
                st.z0(2, (b7 >> 6) & 1);
            }
            st.z0(3, (b7 >> 5) & 1);
            st.z0(4, (b7 >> 4) & 1);
            st.z0(5, (b7 >> 3) & 1);
            return;
        }
        if (b4 == 33) {
            if (pt.a()) {
                byte b8 = bArr[i2 + 3];
                this.f8542d = (bArr[i2 + 2] & 255) | 128;
                int i34 = 0;
                while (true) {
                    iArr2 = this.f8544f;
                    if (i34 >= iArr2.length) {
                        break;
                    }
                    int i35 = this.f8542d;
                    if (i35 == iArr2[i34][0]) {
                        if (i35 == 0) {
                            break;
                        }
                        this.f8543e = i34;
                        break;
                    }
                    i34++;
                }
                if ((b8 & 255) != 0) {
                    if (i34 < iArr2.length) {
                        l0.b0.l0(iArr2[i34][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i36 = this.f8543e;
                    if (i36 < iArr2.length && i36 != 255) {
                        l0.b0.l0(iArr2[i36][1], 1);
                    }
                    this.f8543e = 255;
                    return;
                }
            }
            return;
        }
        if (b4 == 34) {
            if (pt.a()) {
                byte b9 = bArr[i2 + 2];
                byte b10 = bArr[i2 + 3];
                if (b9 == 1 && b10 != (i7 = this.f8547i)) {
                    if (b10 > i7) {
                        for (int i37 = 0; i37 < b10 - this.f8547i; i37++) {
                            l0.b0.l0(7, 0);
                        }
                        l0.b0.l0(7, 1);
                    } else if (b10 < i7) {
                        for (int i38 = 0; i38 < this.f8547i - b10; i38++) {
                            l0.b0.l0(8, 0);
                        }
                        l0.b0.l0(8, 1);
                    }
                    this.f8547i = b10;
                    return;
                }
                return;
            }
            return;
        }
        if (b4 != 49) {
            if (b4 != 50) {
                return;
            }
            st.z0(99, bArr[i2 + 8] & 255);
            st.z0(100, bArr[i2 + 11] & 255);
            st.z0(101, bArr[i2 + 14] & 255);
            return;
        }
        int i39 = pt.f9195c;
        if (i39 == 4 || i39 == 5) {
            return;
        }
        byte b11 = bArr[i2 + 2];
        st.z0(10, (b11 & 64) == 0 ? 0 : 1);
        st.z0(14, (b11 >> 2) & 1);
        int[] iArr3 = new int[1];
        iArr3[0] = (b11 & 3) == 0 ? 0 : 1;
        st.z0(11, iArr3);
        byte b12 = bArr[i2 + 3];
        int[] iArr4 = new int[1];
        iArr4[0] = (b12 & 16) == 0 ? 1 : 0;
        st.z0(12, iArr4);
        st.z0(13, (b12 >> 3) & 1);
        byte b13 = bArr[i2 + 4];
        st.z0(16, (b13 >> 5) & 1);
        st.z0(65, (b13 >> 4) & 1);
        byte b14 = bArr[i2 + 6];
        if (b14 != 10) {
            switch (b14) {
                case 2:
                    i10 = 0;
                    i9 = 0;
                    i8 = 1;
                    break;
                case 3:
                    i8 = 0;
                    i10 = 0;
                    i9 = 1;
                    break;
                case 4:
                    i10 = 0;
                    i8 = 1;
                    i9 = 1;
                    break;
                case 5:
                    i8 = 0;
                    i10 = 1;
                    i9 = i10;
                    break;
                case 6:
                    i8 = 0;
                    i9 = 0;
                    i10 = 1;
                    break;
                case 7:
                    i9 = 0;
                    i8 = 1;
                    i10 = 1;
                    break;
                default:
                    i8 = 0;
                    break;
            }
            st.z0(18, i8);
            st.z0(19, i10);
            st.z0(20, i9);
            i11 = bArr[i2 + 7] & 255;
            if (i11 > 8) {
                i12 = 8;
            } else {
                i12 = i11;
            }
            st.z0(21, i12);
            b2 = bArr[i2 + 8];
            if (b2 != -1) {
                st.z0(27, -3);
            } else if (b2 != 0) {
                st.z0(27, b2 & 255);
            } else {
                st.z0(27, -2);
            }
            b3 = bArr[i2 + 9];
            if (b3 != -1) {
                st.z0(28, -3);
            } else if (b3 != 0) {
                st.z0(28, b3 & 255);
            } else {
                st.z0(28, -2);
            }
            if (pt.a()) {
                d3(bArr[i2 + 13] & 255);
            }
        }
        i8 = 1;
        i10 = i8;
        i9 = i10;
        st.z0(18, i8);
        st.z0(19, i10);
        st.z0(20, i9);
        i11 = bArr[i2 + 7] & 255;
        if (i11 > 8) {
            i12 = 8;
        } else {
            i12 = i11;
        }
        st.z0(21, i12);
        b2 = bArr[i2 + 8];
        if (b2 != -1) {
            st.z0(27, -3);
        } else if (b2 != 0) {
            st.z0(27, b2 & 255);
        } else {
            st.z0(27, -2);
        }
        b3 = bArr[i2 + 9];
        if (b3 != -1) {
            st.z0(28, -3);
        } else if (b3 != 0) {
            st.z0(28, b3 & 255);
        } else {
            st.z0(28, -2);
        }
        if (pt.a()) {
            d3(bArr[i2 + 13] & 255);
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f8545g.j();
        st.r0(this.f8555q);
        u0.c.f17381m.d(this.f8554p);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 103) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length < 2) {
                return;
            }
            z.k.s(227, 2, 61, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 1) {
            if (i2 == 1005 && iArr != null && iArr.length > 0) {
                if (iArr[0] < 0) {
                    iArr[0] = 0;
                } else if (iArr[0] > 2) {
                    iArr[0] = 2;
                }
                iArr[0] = iArr[0] + 1;
                e3(iArr[0]);
                return;
            }
            return;
        }
        if (iArr != null) {
            switch (iArr[0]) {
                case 9:
                    if (pt.W != 0) {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 11, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 11, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 11, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    } else {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    }
                    break;
                case 10:
                    if (pt.W != 0) {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, DhcpPacket.DHCP_HOST_NAME, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, DhcpPacket.DHCP_HOST_NAME, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, DhcpPacket.DHCP_HOST_NAME, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    } else {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    }
                    break;
                case 11:
                    if (pt.W != 0) {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 10, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 10, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 10, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    } else {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    }
                    break;
                case 12:
                    if (pt.W != 0) {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 9, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 9, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, 9, (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    } else {
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                        f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    }
                    break;
                default:
                    f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    f3(new byte[]{46, DhcpPacket.DHCP_LEASE_TIME, 5, (byte) iArr[0], (byte) this.f8556r[this.f8557s % 2], 37, 0, -86, 0});
                    break;
            }
        }
        int i3 = this.f8557s + 1;
        this.f8557s = i3;
        this.f8557s = i3 % 2;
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
        if (this.f8550l + bArr.length > 1024) {
            this.f8550l = 0;
            this.f8551m = 0;
            this.f8552n = 0;
        }
        System.arraycopy(bArr, 0, this.f8549k, this.f8550l, bArr.length);
        int length2 = this.f8550l + bArr.length;
        this.f8550l = length2;
        int i6 = this.f8552n;
        if (i6 != 0) {
            if (i6 >= length2) {
                return;
            }
            byte b2 = this.f8549k[1];
            int i7 = 2;
            while (true) {
                i4 = this.f8552n;
                if (i7 >= i4) {
                    break;
                }
                b2 = (byte) (b2 + this.f8549k[i7]);
                i7++;
            }
            byte b3 = (byte) (b2 ^ 255);
            byte[] bArr2 = this.f8549k;
            if (b3 == bArr2[i4]) {
                U2(bArr2, 1, i4 - 1);
                z.a.f18154i.i(new byte[]{-1});
                this.f8551m = this.f8552n + 1;
            } else {
                this.f8551m = 1;
            }
            this.f8552n = 0;
        }
        int i8 = this.f8550l - 2;
        while (true) {
            i2 = this.f8551m;
            if (i2 >= i8) {
                break;
            }
            byte[] bArr3 = this.f8549k;
            if (bArr3[i2] == 46) {
                int i9 = bArr3[i2 + 2] & 255;
                this.f8552n = i9;
                int i10 = i9 + i2 + 3;
                this.f8552n = i10;
                if (i10 >= this.f8550l) {
                    this.f8552n = i10 - i2;
                    break;
                }
                byte b4 = bArr3[i2 + 1];
                int i11 = i2 + 2;
                while (true) {
                    i3 = this.f8552n;
                    if (i11 >= i3) {
                        break;
                    }
                    b4 = (byte) (b4 + this.f8549k[i11]);
                    i11++;
                }
                byte b5 = (byte) (b4 ^ 255);
                byte[] bArr4 = this.f8549k;
                if (b5 == bArr4[i3]) {
                    int i12 = this.f8551m;
                    byte b6 = bArr4[i12 + 1];
                    this.f8553o = b6;
                    bArr4[i12 + 1] = bArr4[i12 + 2];
                    bArr4[i12 + 2] = b6;
                    U2(bArr4, i12 + 1, (i3 - i12) - 1);
                    z.a.f18154i.i(new byte[]{-1});
                    this.f8551m = this.f8552n;
                } else {
                    this.f8551m++;
                }
                this.f8552n = 0;
            }
            this.f8551m++;
        }
        if (i2 != 0) {
            int i13 = this.f8550l - i2;
            this.f8550l = i13;
            if (i13 != 0) {
                byte[] bArr5 = this.f8549k;
                System.arraycopy(bArr5, i2, bArr5, 0, i13);
            }
            this.f8551m = 0;
        }
    }

    public final void e3(int i2) {
        f8539t = i2;
        z.k.s(227, 2, -14, 10, (byte) i2);
        int iB = this.f8545g.b(1, 0);
        int i3 = f8539t;
        if (iB != i3) {
            this.f8545g.g(1, i3);
        }
    }
}
