package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.Bundle;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class fa extends nt {
    public static int[] I = {0, 0, 2, 3, 4, 5, 8, 9, 6, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5142b;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j f5154n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5143c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5144d = 255;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[][] f5145e = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 2}, new int[]{6, 12}, new int[]{7, 18}, new int[]{8, 26}, new int[]{9, 13}, new int[]{10, 18}, new int[]{16, 9}, new int[]{17, 54}, new int[]{18, 25}, new int[]{19, 21}, new int[]{20, 18}, new int[]{21, 7}, new int[]{22, 8}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f5146f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5147g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f5148h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f5149i = 0.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5150j = 255;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5151k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f5152l = new b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f5153m = new c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f5155o = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f5156p = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5157q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5158r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5159s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5160t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5161u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5162v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5163w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5164x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f5165y = 255;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Runnable f5166z = new d();
    public byte A = 5;
    public Runnable B = new e();
    public Runnable C = new f();
    public Runnable D = new g();
    public Runnable E = new h();
    public long F = -1;
    public int G = -1;
    public Runnable H = new i();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.g();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fa faVar = fa.this;
            if (faVar.f5163w == 0) {
                faVar.f5149i = u0.b.f17354s0;
                if ((fa.this.f5149i <= 22.5d && fa.this.f5149i >= 0.0f) || (fa.this.f5149i >= 337.5d && fa.this.f5149i <= 360.0f)) {
                    fa.this.f5151k = 1;
                } else if (fa.this.f5149i > 22.5d && fa.this.f5149i < 67.5d) {
                    fa.this.f5151k = 2;
                } else if (fa.this.f5149i >= 67.5d && fa.this.f5149i <= 112.5d) {
                    fa.this.f5151k = 3;
                } else if (fa.this.f5149i > 112.5d && fa.this.f5149i < 157.5d) {
                    fa.this.f5151k = 4;
                } else if (fa.this.f5149i >= 157.5d && fa.this.f5149i <= 202.5d) {
                    fa.this.f5151k = 5;
                } else if (fa.this.f5149i > 202.5d && fa.this.f5149i < 247.5d) {
                    fa.this.f5151k = 6;
                } else if (fa.this.f5149i >= 247.5d && fa.this.f5149i <= 292.5d) {
                    fa.this.f5151k = 7;
                } else if (fa.this.f5149i <= 292.5d || fa.this.f5149i >= 337.5d) {
                    fa.this.f5151k = 1;
                } else {
                    fa.this.f5151k = 8;
                }
                if (fa.this.f5151k != fa.this.f5150j) {
                    z.k.s(227, 2, 1, fa.this.f5151k);
                    fa faVar2 = fa.this;
                    faVar2.f5150j = faVar2.f5151k;
                }
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (u0.b.D == 8) {
                    fa.this.t3((byte) 112, u0.b.l3);
                    fa.this.t3((byte) 113, u0.b.m3);
                    fa.this.t3((byte) 114, u0.b.n3);
                } else {
                    fa.this.t3((byte) 112, " ");
                    fa.this.t3((byte) 113, " ");
                    fa.this.t3((byte) 114, " ");
                }
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fa.this.c3(0);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(fa.this.C);
            fa.this.A = (byte) 5;
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fa faVar = fa.this;
            byte b2 = (byte) (faVar.A - 1);
            faVar.A = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            } else {
                l0.b0.p0(faVar.C);
                fa.this.A = (byte) 5;
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fa.this.b3(u0.b.N3);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            switch (h0.c.E) {
                case 0:
                    i2 = 15;
                    break;
                case 1:
                case 2:
                case 6:
                default:
                    i2 = 0;
                    break;
                case 3:
                    i2 = 2;
                    break;
                case 4:
                    i2 = 1;
                    break;
                case 5:
                    i2 = 3;
                    break;
            }
            int[] iArr = new int[62];
            iArr[0] = -29;
            iArr[1] = -120;
            iArr[2] = 59;
            iArr[3] = 0;
            iArr[4] = (byte) i2;
            int i3 = h0.c.P / 1000;
            iArr[5] = i3 / 60;
            iArr[6] = ((byte) i3) % DhcpPacket.DHCP_VENDOR_CLASS_ID;
            iArr[7] = 2;
            try {
                fa.this.u3(iArr, 36, h0.c.f2498h);
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            }
            z.k.s(iArr);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 6000;
            int i2 = !DateFormat.is24HourFormat(App.c()) ? 1 : 0;
            if (fa.this.F == millis && fa.this.G == i2) {
                return;
            }
            fa.this.F = millis;
            fa.this.G = i2;
            z.k.s(227, -123, 7, ((byte) time.year) - 2000, (byte) (time.month + 1), (byte) time.monthDay, (byte) time.hour, (byte) time.minute, i2, 0);
        }
    }

    public class j extends BroadcastReceiver {
        public j() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0042 A[Catch: Exception -> 0x00ed, TryCatch #0 {Exception -> 0x00ed, blocks: (B:5:0x0020, B:7:0x002a, B:11:0x0037, B:13:0x003b, B:14:0x0042, B:16:0x0049, B:18:0x0051, B:20:0x005b, B:21:0x0063, B:23:0x006d, B:24:0x008a, B:26:0x0094, B:27:0x009d, B:29:0x00a7, B:30:0x00b0, B:32:0x00ba, B:34:0x00c0, B:36:0x00cb), top: B:41:0x0020 }] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Bundle extras = intent.getExtras();
            if (!"AUTONAVI_STANDARD_BROADCAST_SEND".equals(action) || extras == null) {
                return;
            }
            try {
                boolean z2 = false;
                if (extras.getInt("KEY_TYPE") == 10019) {
                    int i2 = extras.getInt("EXTRA_STATE");
                    if (i2 != 2 && i2 != 39) {
                        switch (i2) {
                            case 8:
                            case 10:
                                fa faVar = fa.this;
                                faVar.f5164x = 1;
                                faVar.f5163w = 1;
                                z2 = true;
                                break;
                            case 9:
                            case 11:
                            case 12:
                                fa faVar2 = fa.this;
                                faVar2.f5164x = 0;
                                faVar2.f5163w = 0;
                                z2 = true;
                                break;
                        }
                    } else {
                        fa faVar3 = fa.this;
                        faVar3.f5164x = 0;
                        faVar3.f5163w = 0;
                        z2 = true;
                    }
                }
                if (extras.getInt("KEY_TYPE") == 10001) {
                    if (fa.this.f5158r != extras.getInt("SEG_REMAIN_DIS")) {
                        fa.this.f5158r = extras.getInt("SEG_REMAIN_DIS");
                    }
                    if (fa.this.f5157q != extras.getInt("ROUTE_REMAIN_DIS")) {
                        fa.this.f5157q = extras.getInt("ROUTE_REMAIN_DIS");
                        fa.this.f5161u = ((extras.getInt("ROUTE_ALL_DIS") - extras.getInt("ROUTE_REMAIN_DIS")) * 100) / extras.getInt("ROUTE_ALL_DIS");
                        z2 = true;
                    }
                    if (fa.this.f5159s != extras.getInt("CAR_DIRECTION")) {
                        fa.this.f5159s = extras.getInt("CAR_DIRECTION");
                        z2 = true;
                    }
                    if (fa.this.f5160t != extras.getInt("ROUTE_ALL_TIME")) {
                        fa.this.f5160t = extras.getInt("ROUTE_ALL_TIME");
                        z2 = true;
                    }
                    if (fa.this.f5162v != extras.getInt("ICON") && extras.getInt("KEY_TYPE") == 10001) {
                        fa.this.f5162v = extras.getInt("ICON");
                        z2 = true;
                    }
                }
                if (z2) {
                    fa.this.c3(1);
                    o1.j.e(o1.l.a(), fa.this.f5166z);
                    o1.j.b(o1.l.a(), fa.this.f5166z, 10000L);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public /* synthetic */ j(fa faVar, a aVar) {
            this();
        }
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
        int i2 = iArr[0];
        if (i2 == 33) {
            if (iArr[1] != 0) {
                if (pt.f9203g[10] == 0) {
                    a3(128, 0);
                    return;
                }
                return;
            } else {
                if (pt.f9203g[10] == 1) {
                    a3(128, 0);
                    return;
                }
                return;
            }
        }
        if (i2 == 34) {
            if (iArr[1] != 0) {
                if (pt.f9203g[11] == 0) {
                    a3(2, 0);
                    return;
                }
                return;
            } else {
                if (pt.f9203g[11] == 1) {
                    a3(2, 0);
                    return;
                }
                return;
            }
        }
        if (i2 == 41) {
            if (iArr[1] != 0) {
                a3(2, 3);
                return;
            } else {
                a3(1, 3);
                return;
            }
        }
        if (i2 == 42) {
            if (iArr[1] != 0) {
                a3(2, 3);
                return;
            } else {
                a3(1, 3);
                return;
            }
        }
        if (i2 == 67) {
            int i3 = iArr[1];
            if (i3 == 2) {
                z.k.s(227, 200, 1, 0);
                return;
            }
            if (i3 == 3) {
                z.k.s(227, 200, 1, 1);
                return;
            } else if (i3 == 4) {
                z.k.s(227, 200, 1, 2);
                return;
            } else {
                if (i3 != 5) {
                    return;
                }
                z.k.s(227, 200, 1, 3);
                return;
            }
        }
        if (i2 != 68) {
            switch (i2) {
                case 36:
                    if (iArr[1] == 0) {
                        if (pt.f9203g[65] == 1) {
                            a3(16, 0);
                        }
                    } else if (pt.f9203g[65] == 0) {
                        a3(16, 0);
                    }
                    break;
                case 37:
                    if (iArr[1] == 0) {
                        if (pt.f9203g[16] == 1) {
                            a3(4, 1);
                        }
                    } else if (pt.f9203g[16] == 0) {
                        a3(4, 1);
                    }
                    break;
                case 38:
                    if (iArr[1] == 0) {
                        if (pt.f9203g[12] == 1) {
                            a3(1, 2);
                        }
                    } else if (pt.f9203g[12] == 0) {
                        a3(1, 2);
                    }
                    break;
                case 39:
                    int i4 = pt.f9203g[21];
                    int i5 = iArr[1];
                    if (i5 == -2) {
                        a3(1, 1);
                        break;
                    } else if (i5 == -1) {
                        a3(2, 1);
                        break;
                    }
                    break;
            }
            return;
        }
        if (iArr[1] == 10) {
            z.k.s(227, -17, 3, 125, 1, 1);
            return;
        }
        if (iArr[1] == 9) {
            z.k.s(227, -17, 3, 125, 1, 1);
            return;
        }
        if (iArr[1] == 1) {
            z.k.s(227, -17, 4, 125, 2, 2, 1);
            return;
        }
        if (iArr[1] == 2) {
            z.k.s(227, -17, 4, 125, 2, 2, 11);
            return;
        }
        if (iArr[1] == 3) {
            z.k.s(227, -17, 4, 125, 2, 0, 1);
            return;
        }
        if (iArr[1] == 4) {
            z.k.s(227, -17, 4, 125, 2, 0, 11);
            return;
        }
        if (iArr[1] == 5) {
            z.k.s(227, -17, 4, 125, 2, 3, 1);
            return;
        }
        if (iArr[1] == 6) {
            z.k.s(227, -17, 4, 125, 2, 3, 11);
            return;
        }
        if (iArr[1] == 7) {
            z.k.s(227, -17, 4, 125, 2, 1, 1);
            return;
        }
        if (iArr[1] == 8) {
            z.k.s(227, -17, 4, 125, 2, 1, 11);
        } else if (iArr[1] == 11) {
            z.k.s(227, -17, 4, 125, 2, 16, 1);
        } else if (iArr[1] == 12) {
            z.k.s(227, -17, 4, 125, 2, 16, 11);
        }
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            w0.e.f17810a.a(this.f5148h, 1);
            l0.b0.b(this.f5148h);
        }
        int i2 = pt.f9195c;
        if (i2 != 1) {
            a aVar = null;
            if (i2 == 2 || i2 == 3) {
                ot otVar = this.f8513a;
                otVar.f8824a = new String[]{"com.syu.canbus"};
                otVar.f8828e = 1;
                otVar.f8829f = 1;
                otVar.f8830g = 0;
                if (App.c().getResources().getConfiguration().orientation != 1) {
                    this.f8513a.f8832i = 1;
                } else {
                    this.f8513a.f8832i = 0;
                }
                this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 68, 67};
                this.f5154n = new j(this, aVar);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
                App.c().registerReceiver(this.f5154n, intentFilter);
                u0.c.f17383o.a(this.f5153m, 1);
                u0.c.f17384p.a(this.f5153m, 1);
                u0.c.f17385q.a(this.f5153m, 1);
                o1.h.f16860a.a(this.f5152l, 1);
            } else {
                ot otVar2 = this.f8513a;
                otVar2.f8824a = null;
                otVar2.f8828e = 1;
                otVar2.f8829f = 1;
                otVar2.f8830g = 0;
                otVar2.f8832i = 0;
            }
        } else {
            ot otVar3 = this.f8513a;
            otVar3.f8824a = new String[]{"com.syu.canbus"};
            otVar3.f8828e = 1;
            otVar3.f8829f = 1;
            otVar3.f8830g = 0;
            otVar3.f8832i = 0;
        }
        u0.c.f17381m.a(this.B, 1);
        st.A(this.H);
        u0.c.f17392x.a(this.D, 1);
        h0.d.f2523a.a(this.E, 1);
        h0.d.f2525c.a(this.E, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 2) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f5143c = b3 & 255;
                int i4 = 0;
                while (true) {
                    iArr = this.f5145e;
                    if (i4 >= iArr.length) {
                        break;
                    }
                    int i5 = this.f5143c;
                    if (i5 == iArr[i4][0]) {
                        if (i5 != 0) {
                            this.f5142b = i4;
                        }
                        this.f5144d = i5;
                        break;
                    }
                    i4++;
                }
                if (this.f5144d == 18 && this.f5143c == 0) {
                    if (this.f5146f) {
                        this.f5146f = false;
                    } else if (u0.b.f17327j == 1) {
                        l0.b0.l0(25, 0);
                        l0.b0.l0(25, 1);
                    } else {
                        l0.b0.l0(12, 0);
                        l0.b0.l0(12, 1);
                    }
                    this.f5144d = this.f5143c;
                    return;
                }
                int i6 = this.f5143c;
                if (i6 == 10) {
                    if ((b4 & 255) == 1) {
                        int i7 = h0.c.E;
                        if (i7 == 3 || i7 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                            return;
                        } else {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                            return;
                        }
                    }
                    return;
                }
                if (i6 == 18) {
                    if (this.f5147g != b4) {
                        this.f5147g = b4;
                        if (b4 == 1) {
                            this.f5146f = false;
                            return;
                        } else {
                            if (b4 == 2) {
                                this.f5146f = true;
                                l0.b0.l0(25, 0);
                                l0.b0.l0(25, 1);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                if (i6 == 21) {
                    for (int i8 = 0; i8 < (b4 & 255); i8++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    return;
                }
                if (i6 == 22) {
                    for (int i9 = 0; i9 < (b4 & 255); i9++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    return;
                }
                if ((b4 & 255) != 0) {
                    if (i4 < iArr.length) {
                        l0.b0.l0(iArr[i4][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i4 <= iArr.length) {
                        l0.b0.l0(iArr[this.f5142b][1], 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 3) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            st.z0(10, (b5 >> 7) & 1);
            st.z0(11, (b5 >> 6) & 1);
            int[] iArr2 = new int[1];
            iArr2[0] = ((b5 >> 5) & 1) == 1 ? 0 : 1;
            st.z0(12, iArr2);
            st.z0(13, (b5 >> 4) & 1);
            st.z0(14, (b5 >> 3) & 1);
            st.z0(65, (b5 >> 1) & 1);
            st.z0(16, (b5 >> 0) & 1);
            st.z0(18, (b6 >> 7) & 1);
            st.z0(19, (b6 >> 6) & 1);
            st.z0(20, (b6 >> 5) & 1);
            st.z0(21, b6 & DhcpPacket.DHCP_DOMAIN_NAME);
            int i10 = i2 + 4;
            int i11 = bArr[i10] & 255;
            if (i11 == 0) {
                st.z0(27, -2);
            } else if (i11 == 14) {
                st.z0(27, -3);
            } else if (i11 != 127) {
                int i12 = pt.f9195c;
                if (i12 == 2 || i12 == 3) {
                    st.z0(27, i11);
                } else {
                    st.z0(27, i11 + 16);
                }
            } else {
                st.z0(27, -1);
            }
            if (pt.f9191a == 65843) {
                int i13 = bArr[i10] & 255;
                if (i13 == 0) {
                    st.z0(28, -2);
                } else if (i13 == 14) {
                    st.z0(28, -3);
                } else if (i13 != 127) {
                    st.z0(28, i13 + 16);
                } else {
                    st.z0(28, -1);
                }
            } else {
                int i14 = bArr[i2 + 5] & 255;
                if (i14 == 0) {
                    st.z0(28, -2);
                } else if (i14 == 14) {
                    st.z0(28, -3);
                } else if (i14 != 127) {
                    int i15 = pt.f9195c;
                    if (i15 == 2 || i15 == 3) {
                        st.z0(28, i14);
                    } else {
                        st.z0(28, i14 + 16);
                    }
                } else {
                    st.z0(28, -1);
                }
            }
            int i16 = pt.f9195c;
            if (i16 == 2 || i16 == 3) {
                st.z0(53, (bArr[i2 + 7] >> 7) & 1);
                return;
            }
            return;
        }
        if (b2 == 4) {
            byte b7 = bArr[i2 + 3];
            byte b8 = bArr[i2 + 4];
            st.z0(100, b7 & 1);
            st.z0(99, (b7 >> 1) & 1);
            st.z0(101, (b7 >> 2) & 1);
            st.z0(102, (b7 >> 3) & 1);
            st.z0(103, (b7 >> 4) & 1);
            st.z0(104, (b7 >> 5) & 1);
            st.z0(105, (b7 >> 6) & 1);
            st.z0(106, (b8 >> 7) & 1);
            st.z0(107, b8 & DhcpPacket.DHCP_DOMAIN_NAME);
            int i17 = i2 + 5;
            st.z0(108, (bArr[i17] >> 7) & 1);
            st.z0(109, (bArr[i17] >> 6) & 1);
            st.z0(110, (bArr[i17] >> 4) & 3);
            int i18 = i2 + 6;
            st.z0(111, (bArr[i18] >> 7) & 1);
            st.z0(114, (bArr[i18] >> 4) & 7);
            st.z0(115, (bArr[i18] >> 2) & 3);
            st.z0(112, bArr[i2 + 7] & 255);
            st.z0(113, bArr[i2 + 8] & 255);
            return;
        }
        if (b2 == 6) {
            byte b9 = bArr[i2 + 2];
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (b9 >> 6) & 1);
                st.z0(1, (b9 >> 7) & 1);
            } else {
                st.z0(2, (b9 >> 7) & 1);
                st.z0(1, (b9 >> 6) & 1);
            }
            st.z0(3, (b9 >> 4) & 1);
            st.z0(4, (b9 >> 5) & 1);
            st.z0(5, (b9 >> 3) & 1);
            st.z0(0, (b9 >> 2) & 1);
            return;
        }
        if (b2 == 7) {
            u0.d.R2(l0.c0.h1(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.h1(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.h1(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.h1(bArr[i2 + 5] & 255));
            return;
        }
        if (b2 != 8) {
            if (b2 == 10) {
                st.j(bArr[i2 + 3], bArr[i2 + 4], (bArr[i2 + 2] & 1) != 1 ? 1 : 0, 5408);
                return;
            }
            if (b2 != 32) {
                if (b2 != 127) {
                    return;
                }
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            } else {
                if (pt.f9195c == 3) {
                    if ((bArr[i2 + 2] & 255) == 1) {
                        st.a(1);
                        return;
                    } else {
                        st.a(0);
                        return;
                    }
                }
                return;
            }
        }
        int i19 = i2 + 2;
        int i20 = bArr[i19] & 255;
        int i21 = i2 + 3;
        int i22 = bArr[i21] & 255;
        int i23 = i2 + 4;
        int i24 = bArr[i23] & 255;
        int i25 = i2 + 5;
        int i26 = bArr[i25] & 255;
        if (i20 == 0 && i22 == 0 && i24 == 0 && i26 == 0) {
            u0.d.C2(0);
        } else if ((l0.c0.f13057g != i20 || l0.c0.f13058h != i22 || l0.c0.f13059i != i24 || l0.c0.f13060j != i26) && u0.b.f17342o == 0) {
            u0.d.C2(1);
            l0.c0.f13061k = 4;
            l0.b0.b(l0.c0.f13062l);
        }
        l0.c0.f13057g = i20;
        l0.c0.f13058h = i22;
        l0.c0.f13059i = i24;
        l0.c0.f13060j = i26;
        u0.d.D2(l0.c0.h1(bArr[i19] & 255));
        u0.d.E2(l0.c0.h1(bArr[i21] & 255));
        u0.d.F2(l0.c0.h1(bArr[i23] & 255));
        u0.d.G2(l0.c0.h1(bArr[i25] & 255));
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.H);
        h0.d.f2523a.d(this.E);
        h0.d.f2525c.d(this.E);
        u0.c.f17392x.d(this.D);
        u0.c.f17381m.d(this.B);
        l0.b0.p0(this.C);
        u0.c.f17383o.d(this.f5153m);
        u0.c.f17384p.d(this.f5153m);
        u0.c.f17385q.d(this.f5153m);
        o1.h.f16860a.d(this.f5152l);
        w0.e.f17810a.d(this.f5148h);
        l0.b0.p0(this.f5148h);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 116) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, -58, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 1) {
                return;
            }
            z.k.s(227, -57, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
            return;
        }
        if (i2 == 1005 && iArr != null && iArr.length > 0) {
            z.k.s(227, -56, 1, iArr[0]);
        }
    }

    public final void a3(int i2, int i3) {
        if (i3 == 0) {
            z.k.s(227, -57, 6, i2, 0, 0, 0, 0, 0);
        } else if (i3 == 1) {
            z.k.s(227, -57, 6, 0, i2, 0, 0, 0, 0);
        } else if (i3 == 2) {
            z.k.s(227, -57, 6, 0, 0, i2, 0, 0, 0);
        } else if (i3 == 3) {
            z.k.s(227, -57, 6, 0, 0, 0, i2, 0, 0);
        } else if (i3 == 4) {
            z.k.s(227, -57, 6, 0, 0, 0, 0, i2, 0);
        } else if (i3 == 5) {
            z.k.s(227, -57, 6, 0, 0, 0, 0, 0, i2);
        }
        a.i.a0(50L);
        z.k.s(227, -57, 6, 0, 0, 0, 0, 0, 0);
    }

    public final void b3(int i2) {
        int[] iArr = new int[5];
        iArr[0] = 227;
        iArr[1] = 198;
        iArr[2] = 2;
        iArr[3] = 0;
        iArr[4] = i2 == 0 ? 1 : 0;
        z.k.s(iArr);
    }

    public final void c3(int i2) {
        int i3 = this.f5162v;
        if (i3 > 0) {
            int[] iArr = I;
            if (i3 >= iArr.length) {
                return;
            }
            int i4 = this.f5158r;
            z.k.s(227, 148, 5, iArr[i3], (i4 >> 16) & 255, (i4 >> 8) & 255, i4 & 255, i2);
        }
    }

    public final void t3(byte b2, String str) throws UnsupportedEncodingException {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        byte[] bytes = str.getBytes("Windows-936");
        int[] iArr = new int[36];
        iArr[0] = 227;
        iArr[1] = b2;
        iArr[2] = 33;
        iArr[3] = 2;
        int length = bytes.length <= 30 ? bytes.length : 30;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2 + 4] = bytes[i2];
        }
        iArr[length + 4] = 0;
        z.k.s(iArr);
    }

    public final void u3(int[] iArr, int i2, String str) throws UnsupportedEncodingException {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        byte[] bytes = str.getBytes("Windows-936");
        int length = bytes.length <= 26 ? bytes.length : 26;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3 + i2] = bytes[i3];
        }
        iArr[length + i2] = 0;
    }
}
