package k0;

import android.bluetooth.BluetoothClass;
import android.content.Intent;
import android.drm.DrmManagerClient;
import android.media.videoeditor.MediaProperties;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.Time;
import app.App;
import java.nio.charset.Charset;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class hb extends nt {
    public static int K = 0;
    public static int L = 0;
    public static int M = 0;
    public static int N = 0;
    public static int O = 0;
    public static int P = 0;
    public static int Q = 0;
    public static int R = 0;
    public static int S = 0;
    public static int T = 0;
    public static int U = 0;
    public static int V = 0;
    public static int W = 0;
    public static int X = 0;
    public static int Y = 7;
    public static int Z = 7;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static int f5903a0 = 7;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static int f5904b0 = 7;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static int f5905c0 = 7;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static int f5906d0 = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static int f5907e0 = 0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static int f5908f0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static int f5909g0 = 3;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static int f5910h0 = 3;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static int f5911i0 = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5913c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5914d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f5915e = {new int[]{2, 5}, new int[]{3, 34}, new int[]{4, 35}, new int[]{7, 29}, new int[]{8, 6}, new int[]{9, 54}, new int[]{16, 2}, new int[]{17, 2}, new int[]{18, 4}, new int[]{19, 3}, new int[]{20, 7}, new int[]{21, 8}, new int[]{22, 0}, new int[]{23, 3}, new int[]{24, 4}, new int[]{33, 2}, new int[]{34, 11}, new int[]{35, 13}, new int[]{41, 13}, new int[]{42, 55}, new int[]{43, 1}, new int[]{44, 54}, new int[]{45, 18}, new int[]{46, 5}, new int[]{47, 62}, new int[]{48, 18}, new int[]{49, 26}, new int[]{50, 1}, new int[]{51, 24}, new int[]{52, 55}, new int[]{53, 1}, new int[]{54, 54}, new int[]{55, 1}, new int[]{56, 34}, new int[]{57, 35}, new int[]{64, 32}, new int[]{65, 33}, new int[]{66, 20}, new int[]{67, 19}, new int[]{68, 40}, new int[]{69, 41}, new int[]{70, 42}, new int[]{71, 43}, new int[]{72, 44}, new int[]{73, 45}, new int[]{74, 2}, new int[]{80, 21}, new int[]{81, 54}, new int[]{82, 38}, new int[]{83, 58}, new int[]{84, 25}, new int[]{85, 11}, new int[]{86, 3}, new int[]{87, 4}, new int[]{88, 34}, new int[]{89, 35}, new int[]{97, 2}, new int[]{98, 18}, new int[]{128, 25}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5916f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5917g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f5918h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5919i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5920j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f5921k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5922l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f5923m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte f5924n = 5;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f5925o = new d();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f5926p = new e();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f5927q = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5928r = 255;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5929s = 255;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f5930t = new f();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f5931u = new g();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public o1.g0 f5932v = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5933w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f5934x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5935y = 3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f5936z = 4;
    public final int A = 5;
    public final int B = 6;
    public final int C = 7;
    public final int D = 8;
    public final int E = 9;
    public final int F = 10;
    public final int G = 11;
    public final int H = 12;
    public final int I = 13;
    public final int J = 14;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 1) {
                Time time = new Time(Time.getCurrentTimezone());
                time.setToNow();
                z.k.s(227, 8, -90, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 != hb.this.f5920j) {
                if (i2 != 11 && i2 != 13) {
                    z.k.s(227, 5, 198, 4, 0);
                }
                hb.this.f5920j = u0.b.D;
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (pt.f9195c == 1 && u0.b.f17342o == 1) {
                z.k.s(227, 4, 168, 2);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(hb.this.f5926p);
            hb.this.f5924n = (byte) 5;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hb hbVar = hb.this;
            byte b2 = (byte) (hbVar.f5924n - 1);
            hbVar.f5924n = b2;
            if (b2 <= 0) {
                l0.b0.p0(hbVar.f5926p);
                hb.this.f5924n = (byte) 5;
                return;
            }
            hbVar.c3(hbVar.f5932v.b(3, 0));
            z.k.s(227, 4, 143, 127);
            hb hbVar2 = hb.this;
            hbVar2.a3(hbVar2.f5932v.b(4, 7), hb.this.f5932v.b(5, 7), hb.this.f5932v.b(6, 7), hb.this.f5932v.b(8, 7), hb.this.f5932v.b(7, 7), ((hb.this.f5932v.b(9, 0) << 7) & 128) | ((hb.this.f5932v.b(10, 0) << 6) & 64) | (hb.this.f5932v.b(11, 0) & 15), ((hb.this.f5932v.b(12, 3) << 4) & 240) | (hb.this.f5932v.b(13, 3) & 15), hb.this.f5932v.b(14, 1));
            z.k.s(227, 4, 143, 56);
            z.k.s(227, 4, 143, 57);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hb.this.f5927q = u0.b.f17354s0;
            if ((hb.this.f5927q <= 22.5d && hb.this.f5927q >= 0.0f) || (hb.this.f5927q >= 337.5d && hb.this.f5927q <= 360.0f)) {
                hb.this.f5929s = 8;
            } else if (hb.this.f5927q > 22.5d && hb.this.f5927q < 67.5d) {
                hb.this.f5929s = 6;
            } else if (hb.this.f5927q >= 67.5d && hb.this.f5927q <= 112.5d) {
                hb.this.f5929s = 4;
            } else if (hb.this.f5927q > 112.5d && hb.this.f5927q < 157.5d) {
                hb.this.f5929s = 2;
            } else if (hb.this.f5927q >= 157.5d && hb.this.f5927q <= 202.5d) {
                hb.this.f5929s = 0;
            } else if (hb.this.f5927q > 202.5d && hb.this.f5927q < 247.5d) {
                hb.this.f5929s = 14;
            } else if (hb.this.f5927q >= 247.5d && hb.this.f5927q <= 292.5d) {
                hb.this.f5929s = 12;
            } else if (hb.this.f5927q <= 292.5d || hb.this.f5927q >= 337.5d) {
                hb.this.f5929s = 0;
            } else {
                hb.this.f5929s = 10;
            }
            if (hb.this.f5929s != hb.this.f5928r) {
                if (u0.b.f17301a0 == 1) {
                    z.k.s(227, 4, 169, hb.this.f5929s);
                }
                hb hbVar = hb.this;
                hbVar.f5928r = hbVar.f5929s;
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0085  */
        /* JADX WARN: Code duplicated, block: B:25:0x008e  */
        /* JADX WARN: Code duplicated, block: B:26:0x0097  */
        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17301a0 == 0) {
            }
            int i2 = pt.f9195c;
            if (i2 == 7) {
                z.k.s(227, 6, 167, 3, 2, 0);
                return;
            }
            if (i2 == 8) {
                z.k.s(227, 6, 167, 3, 3, 0);
                return;
            }
            switch (i2) {
                case 11:
                    z.k.s(227, 6, 167, 0, 1, 0);
                    break;
                case 12:
                    z.k.s(227, 6, 167, 0, 2, 0);
                    break;
                case 13:
                    z.k.s(227, 6, 167, 0, 3, 0);
                    break;
                case 14:
                    z.k.s(227, 6, 167, 3, 1, 0);
                    break;
                case 15:
                    z.k.s(227, 6, 167, 3, 2, 0);
                    break;
                case 16:
                    z.k.s(227, 6, 167, 3, 3, 0);
                    break;
                default:
                    switch (i2) {
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                            z.k.s(227, 6, 167, 7, 0, 0);
                            break;
                        case 31:
                            z.k.s(227, 6, 167, 80, 1, 0);
                            break;
                        case 32:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                            z.k.s(227, 6, 167, 80, 2, 0);
                            break;
                        case 33:
                            z.k.s(227, 6, 167, 80, 3, 0);
                            break;
                        case 34:
                            z.k.s(227, 6, 167, 4, 1, 0);
                            break;
                        case 35:
                            z.k.s(227, 6, 167, 4, 2, 0);
                            break;
                        case 36:
                            z.k.s(227, 6, 167, 4, 3, 0);
                            break;
                        case 41:
                        case 42:
                        case 43:
                            z.k.s(227, 6, 167, 3, 0, 0);
                            break;
                        case 44:
                            z.k.s(227, 6, 167, 6, 0, 0);
                            break;
                        default:
                            switch (i2) {
                                case 49:
                                    z.k.s(227, 6, 167, 8, 1, 0);
                                    break;
                                case 50:
                                    z.k.s(227, 6, 167, 3, 1, 0);
                                    break;
                                case 51:
                                    z.k.s(227, 6, 167, 3, 2, 0);
                                    break;
                                case 52:
                                    z.k.s(227, 6, 167, 3, 3, 0);
                                    break;
                                default:
                                    switch (i2) {
                                        case 61:
                                            z.k.s(227, 6, 167, 3, 1, 0);
                                            break;
                                        case 62:
                                            z.k.s(227, 6, 167, 3, 2, 0);
                                            break;
                                        case 63:
                                            z.k.s(227, 6, 167, 3, 3, 0);
                                            break;
                                        default:
                                            z.k.s(227, 6, 167, 3, 0, 0);
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f5932v.a();
        st.A(this.f5918h);
        st.A(this.f5931u);
        u0.c.f17381m.a(this.f5925o, 1);
        u0.c.f17374f.a(this.f5923m, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        if (App.c().getResources().getConfiguration().orientation == 1) {
            this.f8513a.f8832i = 0;
        } else {
            this.f8513a.f8832i = 1;
        }
        switch (pt.f9195c) {
            case 11:
            case 12:
            case 13:
                o1.h.f16860a.a(this.f5930t, 1);
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
                this.f8513a.f8832i = 0;
                break;
            case 26:
                u0.c.f17369a.a(this.f5921k, 1);
                break;
        }
        if (pt.f9195c != 13) {
            this.f8513a.f8831h = 0;
        } else {
            this.f8513a.f8831h = 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:250:0x0de3  */
    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2;
        int i4;
        char c2;
        byte b3 = bArr[i2 + 1];
        if (b3 == 1) {
            st.z0(188, bArr[i2 + 4] & 255);
        }
        if (b3 == 2) {
            if (pt.a()) {
                int i5 = bArr[i2 + 2] & 255;
                this.f5913c = i5;
                int i6 = 0;
                while (true) {
                    iArr = this.f5915e;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    int i7 = this.f5913c;
                    if (i7 == iArr[i6][0]) {
                        if (i7 == 0) {
                            break;
                        }
                        this.f5912b = i6;
                        break;
                    }
                    i6++;
                }
                int i8 = this.f5914d;
                int i9 = this.f5913c;
                if (i8 != i9) {
                    if (i9 == 1) {
                        n3();
                    } else if (i9 == 17) {
                        int i10 = h0.c.E;
                        if (i10 == 3) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else if (i10 == 4) {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        } else if (i10 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else if (u0.i.l3().r3()) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                        } else {
                            l0.b0.l0(2, 0);
                            l0.b0.l0(2, 1);
                        }
                    } else if (i9 != 32) {
                        if (i9 == 42) {
                            n3();
                        } else if (i5 == 0) {
                            int i11 = this.f5912b;
                            if (i11 < iArr.length && i11 != 255) {
                                l0.b0.l0(iArr[i11][1], 1);
                            }
                            this.f5912b = 255;
                        } else if (i6 < iArr.length) {
                            l0.b0.l0(iArr[i6][1], 0);
                        }
                    } else if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408OilMileIndexActi")) {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                    } else {
                        o3();
                    }
                    this.f5914d = this.f5913c;
                    return;
                }
                return;
            }
            return;
        }
        if (b3 == 33) {
            byte b4 = bArr[i2 + 2];
            st.z0(10, (b4 >> 7) & 1);
            st.z0(11, (b4 >> 6) & 1);
            int[] iArr2 = new int[1];
            iArr2[0] = ((b4 >> 5) & 1) == 0 ? 0 : 1;
            st.z0(12, iArr2);
            st.z0(54, (b4 >> 4) & 1);
            st.z0(13, (b4 >> 3) & 1);
            int i12 = (b4 >> 2) & 1;
            st.z0(14, i12);
            st.z0(55, i12);
            st.z0(26, (b4 >> 1) & 1);
            st.z0(16, (b4 >> 0) & 1);
            byte b5 = bArr[i2 + 3];
            st.z0(18, (b5 >> 7) & 1);
            st.z0(19, (b5 >> 6) & 1);
            st.z0(20, (b5 >> 5) & 1);
            int[] iArr3 = new int[1];
            iArr3[0] = (b5 & 224) == 0 ? 0 : 1;
            st.z0(49, iArr3);
            int i13 = b5 & DhcpPacket.DHCP_DOMAIN_NAME;
            if (i13 > 9) {
                i13 = 9;
            }
            st.z0(21, i13);
            int i14 = i2 + 4;
            byte b6 = bArr[i14];
            int i15 = i2 + 5;
            byte b7 = bArr[i15];
            if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                b6 = bArr[i15];
                b7 = bArr[i14];
            }
            int i16 = i2 + 6;
            if ((bArr[i16] & 2) == 0) {
                if (b6 == -1) {
                    st.z0(27, -3);
                } else if (b6 != 0) {
                    st.z0(27, b6 & 255);
                } else {
                    st.z0(27, -2);
                }
            }
            if ((bArr[i16] & 2) != 0) {
                b2 = 0;
            } else if (b7 == -1) {
                b2 = 0;
                st.z0(28, -3);
            } else if (b7 != 0) {
                int i17 = b7 & 255;
                b2 = 0;
                st.z0(28, i17);
            } else {
                b2 = 0;
                st.z0(28, -2);
            }
            byte b8 = bArr[i16];
            int[] iArr4 = new int[1];
            iArr4[b2] = (b8 >> 7) & 1;
            st.z0(15, iArr4);
            int[] iArr5 = new int[1];
            iArr5[b2] = (b8 >> 3) & 1;
            st.z0(53, iArr5);
            int[] iArr6 = new int[1];
            iArr6[b2] = (b8 >> b2) & 1;
            st.z0(37, iArr6);
            int[] iArr7 = new int[1];
            if ((bArr[i2 + 7] & 255 & 128) == 0) {
                c2 = 0;
                i4 = 0;
            } else {
                i4 = 1;
                c2 = 0;
            }
            iArr7[c2] = i4;
            st.z0(38, iArr7);
            int i18 = i2 + 8;
            int i19 = (bArr[i18] >> 6) & 3;
            st.z0(52, i19 <= 2 ? i19 : 2);
            st.z0(51, (bArr[i18] >> 6) & 3);
            int i20 = i2 + 9;
            st.z0(22, (bArr[i20] >> 7) & 1);
            st.z0(23, (bArr[i20] >> 6) & 1);
            st.z0(24, (bArr[i20] >> 5) & 1);
            int[] iArr8 = new int[1];
            iArr8[0] = (bArr[i20] & 224) == 0 ? 0 : 1;
            st.z0(50, iArr8);
            return;
        }
        if (b3 == 34) {
            st.z0(248, bArr[i2 + 2] & 255);
            st.z0(249, (bArr[i2 + 4] & 255) | ((bArr[i2 + 3] << 8) & 65280));
            return;
        }
        if (b3 == 39) {
            st.z0(137, bArr[i2 + 2] & 255);
            return;
        }
        if (b3 == 41) {
            if (this.f5919i) {
                return;
            }
            st.i(bArr[i2 + 2] & 255, bArr[i2 + 3] & 255, false, 5450);
            return;
        }
        if (b3 == 61) {
            int i21 = bArr[i2 + 2] & 255;
            int i22 = bArr[i2 + 3] & 255;
            int i23 = bArr[i2 + 4] & 255;
            int i24 = bArr[i2 + 5] & 255;
            int i25 = bArr[i2 + 6] & 255;
            int i26 = bArr[i2 + 7] & 255;
            int i27 = bArr[i2 + 8] & 255;
            int i28 = bArr[i2 + 9] & 255;
            int i29 = bArr[i2 + 10] & 255;
            int i30 = bArr[i2 + 11] & 255;
            int i31 = bArr[i2 + 12] & 255;
            int i32 = bArr[i2 + 13] & 255;
            st.z0(169, i21);
            st.z0(170, i22);
            st.z0(178, i23);
            st.z0(117, i24);
            st.z0(150, i25);
            st.z0(149, i26);
            st.z0(172, i27);
            st.z0(173, i28);
            st.z0(174, i29);
            st.z0(175, i30);
            st.z0(176, i31);
            st.z0(177, i32);
            return;
        }
        if (b3 == 67) {
            int i33 = i2 + 2;
            st.z0(259, (bArr[i33] >> 7) & 1);
            st.z0(260, (bArr[i33] >> 6) & 1);
            st.z0(261, (bArr[i33] >> 4) & 3);
            st.z0(262, (bArr[i33] >> 0) & 15);
            int i34 = i2 + 3;
            st.z0(263, (bArr[i34] >> 7) & 1);
            st.z0(264, (bArr[i34] >> 6) & 1);
            st.z0(265, (bArr[i34] >> 4) & 3);
            st.z0(266, (bArr[i34] >> 0) & 15);
            return;
        }
        if (b3 == 125) {
            int i35 = bArr[i2 + 2] & 255;
            if (i35 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i36 = i2 + 3;
                    l0.c0.b((bArr[i36] >> 3) & 1, (bArr[i36] >> 4) & 1, 0);
                } else {
                    int i37 = i2 + 3;
                    l0.c0.a((bArr[i37] >> 3) & 1, (bArr[i37] >> 4) & 1, 0);
                }
                o1.x.C(pt.f9201f, 1049, new int[]{11, bArr[i2 + 3] & 255}, null, null);
                return;
            }
            if (i35 == 6) {
                o1.x[] xVarArr = pt.f9201f;
                int i38 = i2 + 3;
                o1.x.C(xVarArr, 1049, new int[]{12, (bArr[i38] >> 6) & 1}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{3, (bArr[i38] >> 0) & 1}, null, null);
                o1.x.C(xVarArr, 1049, new int[]{4, (bArr[i2 + 4] >> 0) & 15}, null, null);
                return;
            }
            if (i35 == 3) {
                int i39 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i39);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i39}, null, null);
                return;
            }
            if (i35 == 4) {
                o1.x.C(pt.f9201f, 1049, new int[]{5, ((bArr[i2 + 6] & 255) | ((bArr[i2 + 7] << 8) & 65280)) / 10}, null, null);
                return;
            }
            switch (i35) {
                case 8:
                    st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                    this.f5919i = true;
                    break;
                case 9:
                    int i40 = i2 + 4;
                    o1.x.C(pt.f9201f, 1049, new int[]{2, (bArr[i40] & 255) - 40}, null, null);
                    int i41 = bArr[i40] & 255;
                    if (i41 == 0) {
                        u0.d.A3(0);
                    } else {
                        u0.d.A3((i41 * 10) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
                    }
                    break;
                case 10:
                    st.z0(1032, (bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280));
                    break;
            }
        }
        if (b3 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b3) {
            case 50:
                if (pt.a()) {
                    u0.d.R2(l0.e0.m(bArr[i2 + 3]));
                    int i42 = i2 + 4;
                    u0.d.S2(l0.e0.m(bArr[i42]));
                    u0.d.T2(l0.e0.m(bArr[i42]));
                    u0.d.U2(l0.e0.m(bArr[i2 + 5]));
                    int i43 = i2 + 6;
                    int i44 = bArr[i43] & 255;
                    int i45 = i2 + 7;
                    int i46 = bArr[i45] & 255;
                    int i47 = i2 + 8;
                    int i48 = 255 & bArr[i47];
                    if (u0.b.f17342o == 0) {
                        if (l0.c0.f13057g != i44 || l0.c0.f13058h != i46 || l0.c0.f13059i != i48) {
                            if (i44 < 5 || i46 < 5 || i48 < 5) {
                                u0.d.C2(1);
                            } else if (u0.b.f17345p == 1) {
                                l0.c0.f13061k = 2;
                                l0.b0.b(l0.c0.f13062l);
                            }
                        }
                        l0.c0.f13057g = i44;
                        l0.c0.f13058h = i46;
                        l0.c0.f13059i = i48;
                    }
                    u0.d.D2(l0.e0.m(bArr[i43]));
                    u0.d.E2(l0.e0.m(bArr[i45]));
                    u0.d.F2(l0.e0.m(bArr[i45]));
                    u0.d.G2(l0.e0.m(bArr[i47]));
                }
                break;
            case 51:
                int i49 = ((bArr[i2 + 8] & 255) << 16) | ((bArr[i2 + 9] & 255) << 8) | (bArr[i2 + 10] & 255);
                st.z0(102, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(103, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(104, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                st.z0(98, i49);
                break;
            case 52:
                st.z0(99, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(101, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(105, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 53:
                st.z0(106, ((bArr[i2 + 2] & 255) << 8) | (bArr[i2 + 3] & 255));
                st.z0(109, ((bArr[i2 + 4] & 255) << 8) | (bArr[i2 + 5] & 255));
                st.z0(108, (bArr[i2 + 7] & 255) | ((bArr[i2 + 6] & 255) << 8));
                break;
            case 54:
                l0.f0.a(bArr[i2 + 2]);
                break;
            default:
                switch (b3) {
                    case 56:
                        byte b9 = bArr[i2 + 2];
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
                        st.z0(235, (b9 >> 0) & 1);
                        int i50 = bArr[i2 + 3] & 255;
                        st.z0(133, (i50 >> 7) & 1);
                        st.z0(181, (i50 >> 6) & 1);
                        st.z0(134, (i50 >> 5) & 1);
                        st.z0(189, (i50 >> 4) & 1);
                        st.z0(132, (i50 >> 3) & 1);
                        st.z0(190, (i50 >> 2) & 1);
                        int i51 = bArr[i2 + 4] & 255;
                        st.z0(110, (i51 >> 7) & 1);
                        st.z0(209, (i51 >> 6) & 1);
                        st.z0(118, (i51 >> 5) & 1);
                        st.z0(192, (i51 >> 3) & 3);
                        st.z0(193, (i51 >> 1) & 3);
                        st.z0(182, i51 & 1);
                        int i52 = bArr[i2 + 5] & 255;
                        st.z0(119, i52 >> 5);
                        st.z0(183, (i52 >> 4) & 1);
                        st.z0(171, (i52 >> 3) & 1);
                        int i53 = bArr[i2 + 6] & 255;
                        st.z0(113, i53 >> 6);
                        st.z0(166, (i53 >> 4) & 3);
                        st.z0(BluetoothClass.Device.COMPUTER_PALM_SIZE_PC_PDA, (i53 >> 3) & 1);
                        st.z0(135, (i53 >> 1) & 3);
                        st.z0(194, (i53 >> 0) & 1);
                        int i54 = bArr[i2 + 7] & 255;
                        st.z0(167, (i54 >> 7) & 1);
                        st.z0(168, (i54 >> 6) & 1);
                        st.z0(111, (i54 >> 5) & 1);
                        st.z0(126, (i54 >> 4) & 1);
                        int i55 = bArr[i2 + 8] & 255;
                        st.z0(184, (i55 >> 7) & 1);
                        st.z0(185, (i55 >> 6) & 1);
                        st.z0(191, (i55 >> 5) & 1);
                        st.z0(195, (i55 >> 1) & 1);
                        st.z0(196, (i55 >> 0) & 1);
                        int i56 = bArr[i2 + 9] & 255;
                        st.z0(250, (i56 >> 7) & 1);
                        st.z0(251, (i56 >> 6) & 1);
                        st.z0(252, (i56 >> 5) & 1);
                        st.z0(i.a.Theme_dialogTitleDecorLayout, (i56 >> 4) & 1);
                        st.z0(254, (i56 >> 3) & 1);
                        st.z0(255, (i56 >> 2) & 1);
                        st.z0(256, (i56 >> 1) & 1);
                        st.z0(236, (i56 >> 0) & 1);
                        int i57 = bArr[i2 + 10] & 255;
                        st.z0(257, (i57 >> 7) & 1);
                        st.z0(258, (i57 >> 6) & 1);
                        break;
                    case 57:
                        int i58 = u0.b.N3;
                        if (i58 == 1 || i58 == 2) {
                            st.z0(205, bArr[i2 + 2] & 255);
                            st.z0(206, bArr[i2 + 3] & 255);
                            st.z0(207, bArr[i2 + 4] & 255);
                        }
                        break;
                    case 58:
                        int i59 = bArr[i2 + 2] & 255;
                        int i60 = bArr[i2 + 3] & 255;
                        st.z0(145, i59);
                        st.z0(114, i60);
                        break;
                    default:
                        switch (b3) {
                            case 63:
                                int i61 = i2 + 2;
                                if (this.f5916f != ((bArr[i61] >> 7) & 1)) {
                                    int i62 = (bArr[i61] >> 7) & 1;
                                    this.f5916f = i62;
                                    if (i62 == 1) {
                                        r3();
                                    } else if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408SpeedLimitSetActi")) {
                                        l0.b0.l0(6, 0);
                                        l0.b0.l0(6, 1);
                                    }
                                }
                                if (this.f5917g != ((bArr[i61] >> 6) & 1)) {
                                    int i63 = (bArr[i61] >> 6) & 1;
                                    this.f5917g = i63;
                                    if (i63 == 1) {
                                        q3();
                                    } else if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408CruisingSpeedSetActi")) {
                                        l0.b0.l0(6, 0);
                                        l0.b0.l0(6, 1);
                                    }
                                }
                                break;
                            case 64:
                                int i64 = (bArr[i2 + 2] >> 7) & 1;
                                if (i64 != 0) {
                                    st.a(1);
                                } else if (i64 == 0) {
                                    st.a(0);
                                }
                                break;
                            case 65:
                                int i65 = i2 + 2;
                                st.z0(197, (bArr[i65] >> 7) & 1);
                                st.z0(198, (bArr[i65] >> 6) & 1);
                                st.z0(199, (bArr[i65] >> 5) & 1);
                                st.z0(200, (bArr[i65] >> 4) & 1);
                                st.z0(201, (bArr[i65] >> 3) & 1);
                                st.z0(202, (bArr[i65] >> 2) & 1);
                                st.z0(203, (bArr[i65] >> 1) & 1);
                                st.z0(204, (bArr[i65] >> 0) & 1);
                                break;
                            default:
                                switch (b3) {
                                    case 78:
                                        int i66 = i2 + 2;
                                        if (((bArr[i66] >> 7) & 1) == 1 || ((bArr[i2 + 3] >> 7) & 1) == 1) {
                                            if (!st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408SeatMassageActi")) {
                                                p3();
                                            } else if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408SeatMassageActi")) {
                                                l0.b0.l0(6, 0);
                                                l0.b0.l0(6, 1);
                                            }
                                        }
                                        st.z0(267, (bArr[i66] >> 6) & 3);
                                        st.z0(268, bArr[i2 + 3] & 255);
                                        st.z0(i.a.Theme_findOnPageNextDrawable, bArr[i2 + 4] & 255);
                                        st.z0(i.a.Theme_findOnPagePreviousDrawable, bArr[i2 + 5] & 255);
                                        st.z0(271, 255 & bArr[i2 + 6]);
                                        int i67 = i2 + 7;
                                        st.z0(BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA, (bArr[i67] >> 4) & 3);
                                        st.z0(273, (bArr[i67] >> 0) & 15);
                                        int i68 = i2 + 8;
                                        st.z0(274, (bArr[i68] >> 4) & 3);
                                        st.z0(275, (bArr[i68] >> 0) & 15);
                                        break;
                                    case 79:
                                        st.z0(277, (bArr[i2 + 2] >> 4) & 15);
                                        break;
                                    case 80:
                                        st.z0(278, (bArr[i2 + 2] >> 4) & 15);
                                        st.z0(279, bArr[i2 + 3] & 255);
                                        break;
                                    case 81:
                                        byte b10 = bArr[i2 + 2];
                                        if (b10 == 0) {
                                            st.z0(BluetoothClass.Device.COMPUTER_WEARABLE, bArr[i2 + 3] & 255);
                                            st.z0(281, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                                            st.z0(282, bArr[i2 + 6] & 255);
                                            st.z0(283, bArr[i2 + 7] & 255);
                                            st.z0(284, bArr[i2 + 8] & 255);
                                            st.z0(285, bArr[i2 + 9] & 255);
                                            st.z0(286, bArr[i2 + 10] & 255);
                                            st.z0(287, bArr[i2 + 11] & 255);
                                            break;
                                        } else if (b10 == 1) {
                                            st.z0(MediaProperties.HEIGHT_288, bArr[i2 + 3] & 255);
                                            st.z0(289, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                                            st.z0(290, bArr[i2 + 6] & 255);
                                            st.z0(291, bArr[i2 + 7] & 255);
                                            st.z0(292, bArr[i2 + 8] & 255);
                                            st.z0(293, bArr[i2 + 9] & 255);
                                            st.z0(294, bArr[i2 + 10] & 255);
                                            st.z0(295, bArr[i2 + 11] & 255);
                                            break;
                                        }
                                        break;
                                    case 82:
                                        st.z0(296, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280));
                                        break;
                                    case 83:
                                        st.z0(297, bArr[i2 + 2] & 255);
                                        break;
                                    case 84:
                                        int i69 = i2 + 2;
                                        st.z0(210, bArr[i69] & 255);
                                        byte b11 = bArr[i69];
                                        int i70 = this.f5922l;
                                        if (b11 != i70) {
                                            byte b12 = bArr[i69];
                                            this.f5922l = b12;
                                            if (b12 == 1) {
                                                t3();
                                            } else if (b12 == 2 || b12 == 3) {
                                                s3();
                                            } else if (b12 == 4) {
                                                o1.u.i();
                                            }
                                        } else if ((bArr[i69] == 2 || i70 == 3) && u0.b.D != 13) {
                                            s3();
                                        } else if (bArr[i69] == 1 && u0.b.D != 11) {
                                            t3();
                                        }
                                        if (bArr[i69] == 1) {
                                            st.z0(211, bArr[i2 + 3] & 255);
                                            st.z0(212, (255 & bArr[i2 + 5]) | ((bArr[i2 + 4] << 8) & 65280));
                                            int i71 = i2 + 6;
                                            st.z0(213, (bArr[i71] >> 3) & 1);
                                            st.z0(214, (bArr[i71] >> 2) & 1);
                                            st.z0(215, (bArr[i71] >> 1) & 1);
                                            st.z0(216, (bArr[i71] >> 0) & 1);
                                        } else if (bArr[i69] == 2 || bArr[i69] == 3) {
                                            st.z0(217, bArr[i2 + 3] & 255);
                                            st.z0(218, bArr[i2 + 4] & 255);
                                            st.z0(219, bArr[i2 + 5] & 255);
                                            st.z0(220, bArr[i2 + 6] & 255);
                                            st.z0(221, 255 & bArr[i2 + 7]);
                                            int i72 = i2 + 8;
                                            st.z0(222, (bArr[i72] >> 2) & 1);
                                            st.z0(223, (bArr[i72] >> 1) & 1);
                                            st.z0(224, (bArr[i72] >> 0) & 1);
                                        }
                                        break;
                                    case 85:
                                        st.y0(225, new String(bArr, i2 + 2, 8, Charset.forName("ascii")));
                                        break;
                                    case 86:
                                        st.z0(226, bArr[i2 + 2] & 255);
                                        st.z0(227, bArr[i2 + 3] & 255);
                                        st.z0(228, bArr[i2 + 4] & 255);
                                        st.z0(229, bArr[i2 + 5] & 255);
                                        st.z0(230, bArr[i2 + 6] & 255);
                                        st.z0(231, bArr[i2 + 7] & 255);
                                        int i73 = i2 + 8;
                                        st.z0(232, (bArr[i73] >> 4) & 1);
                                        st.z0(233, bArr[i73] & DhcpPacket.DHCP_DOMAIN_NAME);
                                        st.z0(234, bArr[i2 + 9] & 255);
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f5932v.j();
        st.r0(this.f5918h);
        st.r0(this.f5931u);
        l0.b0.p0(this.f5926p);
        o1.h.f16860a.d(this.f5930t);
        u0.c.f17381m.d(this.f5925o);
        u0.c.f17374f.d(this.f5923m);
        u0.c.f17369a.d(this.f5921k);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 298) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 14) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            m3(8, iArr[0]);
        }
        if (i2 == 100) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, 6, -125, (byte) iArr[0], (byte) iArr[1], (byte) iArr[2]);
            return;
        }
        if (i2 == 1003) {
            a.f.p().t(LogType.CANBUS, "C_CHANGE_PANORAMA  ==== " + iArr[0]);
            if (u0.b.f17342o == 0) {
                z.k.s(227, 4, -88, 1);
                return;
            } else {
                z.k.s(227, 4, -88, 0);
                return;
            }
        }
        if (i2 == 1005) {
            int i3 = pt.f9195c;
            if (i3 == 11 || i3 == 12 || i3 == 13) {
                if (iArr[0] == 2) {
                    z.k.s(227, 4, -88, 8);
                    return;
                } else if (iArr[0] == 1) {
                    z.k.s(227, 4, -88, 6);
                    return;
                } else {
                    if (iArr[0] == 0) {
                        z.k.s(227, 4, -88, 7);
                        return;
                    }
                    return;
                }
            }
            if (iArr[0] == 3) {
                z.k.s(227, 4, -88, 3);
                return;
            }
            if (iArr[0] == 2) {
                z.k.s(227, 4, -88, 4);
                return;
            } else if (iArr[0] == 1) {
                z.k.s(227, 4, -88, 2);
                return;
            } else {
                if (iArr[0] == 0) {
                    z.k.s(227, 4, -88, 5);
                    return;
                }
                return;
            }
        }
        switch (i2) {
            case 9:
                if (iArr != null && iArr.length > 0) {
                    if (iArr[0] != 0) {
                        iArr[0] = 1;
                    }
                    m3(3, iArr[0]);
                    break;
                }
                break;
            case 10:
                if (iArr != null && iArr.length > 0) {
                    m3(4, iArr[0]);
                    break;
                }
                break;
            case 11:
                if (iArr != null && iArr.length > 0) {
                    m3(5, iArr[0]);
                    break;
                }
                break;
            case 12:
                if (iArr != null && iArr.length > 0) {
                    m3(7, iArr[0]);
                    break;
                }
                break;
            default:
                switch (i2) {
                    case 17:
                        if (iArr != null && iArr.length > 0) {
                            m3(12, iArr[0]);
                            break;
                        }
                        break;
                    case 18:
                        if (iArr != null && iArr.length > 0) {
                            m3(13, iArr[0]);
                            break;
                        }
                        break;
                    case 19:
                        if (iArr != null && iArr.length > 0) {
                            m3(14, iArr[0]);
                            break;
                        }
                        break;
                    case 20:
                        if (iArr != null && iArr.length > 0) {
                            m3(15, iArr[0]);
                            break;
                        }
                        break;
                    case 21:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            m3(1, iArr[0]);
                            break;
                        }
                        break;
                    case 22:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            m3(2, iArr[0]);
                            break;
                        }
                        break;
                    case 23:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            m3(16, iArr[0]);
                            break;
                        }
                        break;
                    case 24:
                        if (iArr != null && iArr.length > 0) {
                            m3(9, iArr[0] + 1);
                            break;
                        }
                        break;
                    case 25:
                        if (iArr != null && iArr.length > 0) {
                            m3(10, iArr[0]);
                            break;
                        }
                        break;
                    case 26:
                        if (iArr != null && iArr.length > 0) {
                            m3(11, iArr[0]);
                            break;
                        }
                        break;
                    case 27:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            m3(6, iArr[0]);
                            break;
                        }
                        break;
                    case 28:
                        if (iArr != null && iArr.length > 0) {
                            z.k.s(227, 6, -126, (byte) (iArr[0] == 2 ? 65 : iArr[0] == 3 ? 34 : 0), 0, 0);
                            break;
                        }
                        break;
                    case 29:
                        if (iArr != null && iArr.length > 0) {
                            z.k.s(227, 6, -126, (byte) iArr[0], 0, 0);
                            break;
                        }
                        break;
                    case 30:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            l3(2, iArr[0]);
                            break;
                        }
                        break;
                    case 31:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            l3(3, iArr[0]);
                            break;
                        }
                        break;
                    case 32:
                        if (iArr != null && iArr.length > 0) {
                            if (iArr[0] != 0) {
                                iArr[0] = 1;
                            }
                            l3(1, iArr[0]);
                            break;
                        }
                        break;
                    default:
                        switch (i2) {
                            case 36:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] != 0) {
                                        iArr[0] = 1;
                                    }
                                    l3(7, iArr[0]);
                                    break;
                                }
                                break;
                            case 37:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] != 0) {
                                        iArr[0] = 1;
                                    }
                                    l3(6, iArr[0]);
                                    break;
                                }
                                break;
                            case 38:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] != 0) {
                                        iArr[0] = 1;
                                    }
                                    l3(8, iArr[0]);
                                    break;
                                }
                                break;
                            case 39:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] != 0) {
                                        l3(10, 2);
                                    } else {
                                        l3(10, 1);
                                    }
                                    break;
                                }
                                break;
                            case 40:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] != 0) {
                                        l3(4, 2);
                                    } else {
                                        l3(4, 1);
                                    }
                                    break;
                                }
                                break;
                            case 41:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] != 0) {
                                        l3(5, 2);
                                    } else {
                                        l3(5, 1);
                                    }
                                    break;
                                }
                                break;
                            case 42:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] < 0) {
                                        iArr[0] = 0;
                                    }
                                    if (iArr[0] > 2) {
                                        iArr[0] = 2;
                                    }
                                    l3(9, iArr[0]);
                                    break;
                                }
                                break;
                            case 43:
                                if (iArr != null && iArr.length > 0) {
                                    if (iArr[0] != 0) {
                                        iArr[0] = 1;
                                    }
                                    l3(11, iArr[0]);
                                    break;
                                }
                                break;
                            default:
                                switch (i2) {
                                    case 50:
                                        if (iArr != null && iArr.length > 0) {
                                            if (iArr[0] == 1) {
                                                T = 1;
                                                U = 0;
                                            }
                                            v3();
                                            break;
                                        }
                                        break;
                                    case 51:
                                        if (iArr != null && iArr.length > 0) {
                                            L = iArr[0];
                                            R = 0;
                                            S = 1;
                                            T = 0;
                                            U = 1;
                                            v3();
                                            break;
                                        }
                                        break;
                                    case 52:
                                        if (iArr != null && iArr.length > 0) {
                                            M = iArr[0];
                                            R = 0;
                                            S = 1;
                                            T = 0;
                                            U = 1;
                                            v3();
                                            break;
                                        }
                                        break;
                                    case 53:
                                        if (iArr != null && iArr.length > 0) {
                                            N = iArr[0];
                                            R = 0;
                                            S = 1;
                                            T = 0;
                                            U = 1;
                                            v3();
                                            break;
                                        }
                                        break;
                                    case 54:
                                        if (iArr != null && iArr.length > 0) {
                                            O = iArr[0];
                                            R = 0;
                                            S = 1;
                                            T = 0;
                                            U = 1;
                                            v3();
                                            break;
                                        }
                                        break;
                                    case 55:
                                        if (iArr != null && iArr.length > 0) {
                                            P = iArr[0];
                                            R = 0;
                                            S = 1;
                                            T = 0;
                                            U = 1;
                                            v3();
                                            break;
                                        }
                                        break;
                                    case 56:
                                        if (iArr != null && iArr.length > 0) {
                                            Q = iArr[0];
                                            R = 0;
                                            S = 1;
                                            T = 0;
                                            U = 1;
                                            v3();
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (i2) {
                                            case 60:
                                                if (iArr != null && iArr.length > 0) {
                                                    L = iArr[0];
                                                    R = 1;
                                                    S = 0;
                                                    T = 0;
                                                    U = 1;
                                                    v3();
                                                    break;
                                                }
                                                break;
                                            case 61:
                                                if (iArr != null && iArr.length > 0) {
                                                    M = iArr[0];
                                                    R = 1;
                                                    S = 0;
                                                    T = 0;
                                                    U = 1;
                                                    v3();
                                                    break;
                                                }
                                                break;
                                            case 62:
                                                if (iArr != null && iArr.length > 0) {
                                                    N = iArr[0];
                                                    R = 1;
                                                    S = 0;
                                                    T = 0;
                                                    U = 1;
                                                    v3();
                                                    break;
                                                }
                                                break;
                                            case 63:
                                                if (iArr != null && iArr.length > 0) {
                                                    O = iArr[0];
                                                    R = 1;
                                                    S = 0;
                                                    T = 0;
                                                    U = 1;
                                                    v3();
                                                    break;
                                                }
                                                break;
                                            case 64:
                                                if (iArr != null && iArr.length > 0) {
                                                    P = iArr[0];
                                                    R = 1;
                                                    S = 0;
                                                    T = 0;
                                                    U = 1;
                                                    v3();
                                                    break;
                                                }
                                                break;
                                            case 65:
                                                if (iArr != null && iArr.length > 0) {
                                                    Q = iArr[0];
                                                    R = 1;
                                                    S = 0;
                                                    T = 0;
                                                    U = 1;
                                                    v3();
                                                    break;
                                                }
                                                break;
                                            default:
                                                switch (i2) {
                                                    case 70:
                                                        if (iArr != null && iArr.length > 0) {
                                                            z.k.s(227, 4, -113, (byte) iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 71:
                                                        if (iArr != null && iArr.length > 0) {
                                                            z.k.s(227, 4, -113, (byte) iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 72:
                                                        if (iArr != null && iArr.length > 0) {
                                                            z.k.s(227, 4, -113, (byte) iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 73:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(18, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 74:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(19, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 75:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(20, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 76:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(21, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 77:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(22, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 78:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(17, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 79:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(23, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 80:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            l3(13, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 81:
                                                        if (iArr != null && iArr.length > 0) {
                                                            l3(12, 1);
                                                            a.i.a0(50L);
                                                            l3(12, 0);
                                                            break;
                                                        }
                                                        break;
                                                    case 82:
                                                        b3(iArr[0], iArr[1]);
                                                        break;
                                                    case 83:
                                                        if (iArr != null && iArr.length > 0) {
                                                            z.k.s(227, 4, -115, (byte) iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 84:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(24, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 85:
                                                        if (iArr != null && iArr.length > 0) {
                                                            if (iArr[0] != 0) {
                                                                iArr[0] = 1;
                                                            }
                                                            m3(25, iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 86:
                                                        if (iArr != null && iArr.length > 0) {
                                                            l3(14, 1);
                                                            a.i.a0(50L);
                                                            l3(14, 0);
                                                            break;
                                                        }
                                                        break;
                                                    case 87:
                                                        if (iArr != null && iArr.length > 0) {
                                                            l3(iArr[0], iArr[1]);
                                                            break;
                                                        }
                                                        break;
                                                    case 88:
                                                        if (iArr != null && iArr.length > 0) {
                                                            m3(iArr[0], iArr[1]);
                                                            break;
                                                        }
                                                        break;
                                                    case 89:
                                                        if (iArr != null && iArr.length > 0) {
                                                            c3(iArr[0]);
                                                            break;
                                                        }
                                                        break;
                                                    case 90:
                                                        if (iArr != null && iArr.length > 0) {
                                                            z.k.s(227, 5, -58, iArr[0], iArr[1]);
                                                            break;
                                                        }
                                                        break;
                                                    case 91:
                                                        if (iArr != null && iArr.length > 0) {
                                                            a3(iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5], iArr[6], iArr[7]);
                                                            break;
                                                        }
                                                        break;
                                                    case 92:
                                                        if (iArr != null && iArr.length > 0) {
                                                            z.k.s(227, 5, -123, iArr[0], iArr[1]);
                                                            break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public void a3(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Y = i2;
        Z = i3;
        f5903a0 = i4;
        f5904b0 = i6;
        f5905c0 = i5;
        f5906d0 = (i7 >> 7) & 1;
        f5907e0 = (i7 >> 6) & 1;
        f5908f0 = i7 & 15;
        f5909g0 = (i8 >> 4) & 15;
        f5910h0 = i8 & 15;
        f5911i0 = i9 & 255;
        z.k.s(227, 8, 197, i2, i3, i4, i5, i6, i7, i8, i9);
        st.z0(237, Y);
        int iB = this.f5932v.b(4, 7);
        int i10 = Y;
        if (iB != i10) {
            this.f5932v.g(4, i10);
        }
        st.z0(238, Z);
        int iB2 = this.f5932v.b(5, 7);
        int i11 = Z;
        if (iB2 != i11) {
            this.f5932v.g(5, i11);
        }
        st.z0(239, f5903a0);
        int iB3 = this.f5932v.b(6, 7);
        int i12 = f5903a0;
        if (iB3 != i12) {
            this.f5932v.g(6, i12);
        }
        st.z0(240, f5905c0);
        int iB4 = this.f5932v.b(8, 7);
        int i13 = f5905c0;
        if (iB4 != i13) {
            this.f5932v.g(8, i13);
        }
        st.z0(i.a.Theme_actionModeShareDrawable, f5904b0);
        int iB5 = this.f5932v.b(7, 7);
        int i14 = f5904b0;
        if (iB5 != i14) {
            this.f5932v.g(7, i14);
        }
        st.z0(i.a.Theme_actionModeFindDrawable, f5906d0);
        int iB6 = this.f5932v.b(9, 0);
        int i15 = f5906d0;
        if (iB6 != i15) {
            this.f5932v.g(9, i15);
        }
        st.z0(i.a.Theme_actionModeWebSearchDrawable, f5907e0);
        int iB7 = this.f5932v.b(10, 0);
        int i16 = f5907e0;
        if (iB7 != i16) {
            this.f5932v.g(10, i16);
        }
        st.z0(i.a.Theme_actionModePopupWindowStyle, f5908f0);
        int iB8 = this.f5932v.b(11, 0);
        int i17 = f5908f0;
        if (iB8 != i17) {
            this.f5932v.g(11, i17);
        }
        st.z0(i.a.Theme_preferenceFragmentStyle, f5909g0);
        int iB9 = this.f5932v.b(12, 0);
        int i18 = f5909g0;
        if (iB9 != i18) {
            this.f5932v.g(12, i18);
        }
        st.z0(i.a.Theme_preferencePanelStyle, f5910h0);
        int iB10 = this.f5932v.b(13, 0);
        int i19 = f5910h0;
        if (iB10 != i19) {
            this.f5932v.g(13, i19);
        }
        st.z0(i.a.Theme_preferenceHeaderPanelStyle, f5911i0);
        int iB11 = this.f5932v.b(14, 0);
        int i20 = f5911i0;
        if (iB11 != i20) {
            this.f5932v.g(14, i20);
        }
    }

    public void b3(int i2, int i3) {
        V = i2;
        st.z0(186, i2);
        int iB = this.f5932v.b(1, 0);
        int i4 = V;
        if (iB != i4) {
            this.f5932v.g(1, i4);
        }
        W = i3;
        st.z0(187, i3);
        int iB2 = this.f5932v.b(2, 0);
        int i5 = W;
        if (iB2 != i5) {
            this.f5932v.g(2, i5);
        }
        z.k.s(227, 5, -116, (byte) V, (byte) W);
    }

    public void c3(int i2) {
        X = i2;
        st.z0(56, i2);
        int iB = this.f5932v.b(3, 0);
        int i3 = X;
        if (iB != i3) {
            this.f5932v.g(3, i3);
        }
    }

    public final void l3(int i2, int i3) {
        z.k.s(227, 5, -118, (byte) i2, (byte) i3);
    }

    public final void m3(int i2, int i3) {
        z.k.s(227, 5, -128, (byte) i2, (byte) i3);
    }

    public final void n3() {
        try {
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.canbus.ActivityLauncher");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void o3() {
        if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408OilMileIndexActi")) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.biaozhi408.RZC_BZ408OilMileIndexActi");
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(268435456);
        App.c().startActivity(intent);
    }

    public final void p3() {
        if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408SeatMassageActi")) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.biaozhi408.RZC_BZ408SeatMassageActi");
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(268435456);
        App.c().startActivity(intent);
    }

    public final void q3() {
        if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408CruisingSpeedSetActi")) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.biaozhi408.RZC_BZ408CruisingSpeedSetActi");
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(268435456);
        App.c().startActivity(intent);
    }

    public final void r3() {
        if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ408SpeedLimitSetActi")) {
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.biaozhi408.RZC_BZ408SpeedLimitSetActi");
        intent.addCategory(Intent.CATEGORY_DEFAULT);
        intent.setFlags(268435456);
        App.c().startActivity(intent);
    }

    public final void s3() {
        try {
            if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ407CarCD")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.biaozhi408.RZC_BZ407CarCD");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void t3() {
        try {
            if (st.j0().equals("com.syu.carinfo.rzc.biaozhi408.RZC_BZ407CarRadio")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.biaozhi408.RZC_BZ407CarRadio");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void u3() {
        z.k.s(227, 15, -119, (byte) K, (byte) L, (byte) M, (byte) N, (byte) O, (byte) P, (byte) Q, 0, 0, 0, 0, 0);
    }

    public final void v3() {
        K = 0;
        int i2 = 0 | (R << 7);
        K = i2;
        int i3 = i2 | (S << 6);
        K = i3;
        int i4 = i3 | (T << 5);
        K = i4;
        K = i4 | (U << 4);
        u3();
    }
}
