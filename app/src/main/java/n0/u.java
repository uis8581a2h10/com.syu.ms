package n0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class u extends d4 {
    public c C;
    public Runnable B = new a();
    public Runnable D = new b();
    public final String E = "com.mxnavi.mxnavi.SEND_SOURCE_DATA_TO_MXNAVI";

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y0.f.f18026a != 1) {
                return;
            }
            int[] iArr = y0.f.f18081x0;
            iArr[0] = 10;
            iArr[5] = 8;
            iArr[8] = 10;
            iArr[3] = 8;
            iArr[4] = 8;
            iArr[6] = 7;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u.this.W3();
        }
    }

    public class c extends BroadcastReceiver {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.W3();
            }
        }

        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("com.mxnavi.mxnavi.CMD_NAVI_STARTED".equals(action)) {
                u.this.W3();
            }
            if ("com.mxnavi.mxnavi.MXNAVI_SWTICH_TO_CTL".equals(action)) {
                int i2 = u0.b.D;
                if (i2 == 1) {
                    o1.u.x0();
                    return;
                } else if (i2 == 3) {
                    o1.u.q();
                    return;
                } else {
                    if (i2 != 8) {
                        return;
                    }
                    o1.u.i();
                    return;
                }
            }
            if ("com.mxnavi.mxnavi.MXNAVI_CHANGE_SRC_TYPE".equals(action)) {
                int intExtra = intent.getIntExtra("SrcType", 0);
                if (intExtra == 2) {
                    u0.b.f17306c.c(8);
                    a.i.L(u0.b.D);
                    return;
                } else if (intExtra == 3) {
                    u0.b.f17306c.c(1);
                    o1.l.a().postDelayed(new a(), 500L);
                    return;
                } else {
                    if (intExtra != 4) {
                        return;
                    }
                    u0.b.f17306c.c(3);
                    return;
                }
            }
            if ("com.mxnavi.mxnavi.MXNAVI_CHANGE_RADIO_FREQ".equals(action)) {
                int longExtra = (int) intent.getLongExtra("RadioFreq", 0L);
                if (u0.b.D == 1) {
                    int i3 = w0.d.f17791h;
                    if (i3 >= 65536 && i3 < 131072) {
                        longExtra /= 10;
                    }
                    w0.d.f17785b.l(1, longExtra);
                    return;
                }
                return;
            }
            if ("com.mxnavi.mxnavi.MXNAVI_PLAY_INFO".equals(action)) {
                int intExtra2 = intent.getIntExtra("PlayInfo", 0);
                int i4 = u0.b.D;
                if (intExtra2 == 0) {
                    if (i4 == 1) {
                        w0.d.f17785b.c();
                        return;
                    } else if (i4 == 3) {
                        h0.c.f2486b.V();
                        return;
                    } else {
                        if (i4 != 8) {
                            return;
                        }
                        a.i.J(i4);
                        return;
                    }
                }
                if (intExtra2 == 1) {
                    if (i4 == 1) {
                        w0.d.f17785b.g();
                        return;
                    } else if (i4 == 3) {
                        h0.c.f2486b.i();
                        return;
                    } else {
                        if (i4 != 8) {
                            return;
                        }
                        a.i.N(i4);
                        return;
                    }
                }
                if (intExtra2 != 2) {
                    if (intExtra2 == 4 && i4 == 1) {
                        w0.d.f17785b.x(-1);
                        return;
                    }
                    return;
                }
                if (i4 == 3) {
                    h0.c.f2486b.p();
                } else {
                    if (i4 != 8) {
                        return;
                    }
                    a.i.M(i4);
                }
            }
        }

        public /* synthetic */ c(u uVar, a aVar) {
            this();
        }
    }

    @Override // n0.d4
    public void C3() {
        super.C3();
        y0.g.f18086a.d(this.B);
        u0.c.f17369a.d(this.D);
        y0.g.f18090e.d(this.D);
        u0.c.f17383o.d(this.D);
        u0.c.f17384p.d(this.D);
        u0.c.f17385q.d(this.D);
        u0.c.f17391w.d(this.D);
        u0.c.f17389u.d(this.D);
        w0.e.f17810a.d(this.D);
        w0.e.f17813d.d(this.D);
        w0.e.f17814e.d(this.D);
    }

    @Override // n0.d4
    public void P2() {
        if (g.e.e() == 6) {
            u0.b.w4[3] = 6;
            y0.d.r();
            y0.d.x();
            z.k.g("/dev/ttyS0");
            return;
        }
        z.a.f18168w.a("/dev/snd/sound_spectrogram");
        z.k.c();
        o0.e.f16771g = 0;
        y0.b.f17947b[15] = 3;
        y0.f.f18085z0[15] = 1;
    }

    public final void V3() {
        this.C = new c(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.mxnavi.mxnavi.MXNAVI_SWTICH_TO_CTL");
        intentFilter.addAction("com.mxnavi.mxnavi.MXNAVI_CHANGE_SRC_TYPE");
        intentFilter.addAction("com.mxnavi.mxnavi.MXNAVI_CHANGE_RADIO_FREQ");
        intentFilter.addAction("com.mxnavi.mxnavi.MXNAVI_PLAY_INFO");
        intentFilter.addAction("com.mxnavi.mxnavi.CMD_NAVI_STARTED");
        App.c().registerReceiver(this.C, intentFilter);
    }

    public final void W3() {
        Intent intent = new Intent("com.mxnavi.mxnavi.SEND_SOURCE_DATA_TO_MXNAVI");
        int i2 = u0.b.D;
        int i3 = w0.d.f17792i;
        int i4 = w0.d.f17791h;
        int i5 = 0;
        if (i2 != 1) {
            if (i2 == 3) {
                intent.putExtra("SrcFlag", 4);
                intent.putExtra("SrcName", "BT MUSIC");
                App.c().sendBroadcast(intent);
                return;
            }
            if (i2 != 8) {
                intent.putExtra("SrcFlag", 15);
                App.c().sendBroadcast(intent);
                return;
            }
            intent.putExtra("SrcFlag", 2);
            intent.putExtra("SrcName", "MP3");
            intent.putExtra("MediaName", u0.b.l3);
            intent.putExtra("MediaAuthorName", u0.b.m3);
            intent.putExtra("TrackCount", u0.b.u3);
            intent.putExtra("TrackIndex", u0.b.v3);
            int i6 = u0.b.q3;
            if (i6 == 0) {
                intent.putExtra("PlayMode", 0);
            } else if (i6 == 1) {
                intent.putExtra("PlayMode", 1);
            } else if (i6 == 2) {
                intent.putExtra("PlayMode", 2);
            }
            App.c().sendBroadcast(intent);
            return;
        }
        intent.putExtra("SrcFlag", 3);
        intent.putExtra("SrcName", "RADIO");
        Bundle bundle = new Bundle();
        long[] jArr = new long[8];
        StringBuffer stringBuffer = new StringBuffer();
        if (i4 >= 0 && i4 < 65536) {
            int[] iArr = w0.d.f17787d;
            if (iArr != null && iArr.length >= 8) {
                while (i5 < 8) {
                    int[] iArr2 = w0.d.f17787d;
                    jArr[i5] = iArr2[i5];
                    stringBuffer.append(iArr2[i5]);
                    stringBuffer.append(", ");
                    i5++;
                }
                bundle.putLongArray("RadioList", jArr);
            }
            intent.putExtra("RadioFreq", i3);
        } else if (i4 >= 65536 && i4 <= 131072) {
            int[] iArr3 = w0.d.f17788e;
            if (iArr3 != null && iArr3.length >= 8) {
                while (i5 < 8) {
                    int[] iArr4 = w0.d.f17788e;
                    jArr[i5] = iArr4[i5] * 10;
                    stringBuffer.append(iArr4[i5]);
                    stringBuffer.append(", ");
                    i5++;
                }
                bundle.putLongArray("RadioList", jArr);
            }
            intent.putExtra("RadioFreq", i3 * 10);
        }
        intent.putExtras(bundle);
        App.c().sendBroadcast(intent);
    }

    @Override // n0.d4
    public void b3() {
        g.f.l();
        if (g.e.g() == 1) {
            y0.b.f17947b[15] = 3;
            y0.f.f18085z0[15] = 1;
        } else if (g.e.g() == 2) {
            u0.b.w4[3] = 6;
        }
    }

    @Override // n0.d4
    public void j3() {
        k4.f16509c = "JYT";
        u0.b.Y3 = true;
        m1.a.f13559d = 33;
        p0.b.f17020g = 3;
        super.j3();
        y0.g.f18086a.a(this.B, 0);
        V3();
        u0.c.f17369a.a(this.D, 0);
        y0.g.f18090e.a(this.D, 0);
        u0.c.f17383o.a(this.D, 0);
        u0.c.f17384p.a(this.D, 0);
        u0.c.f17385q.a(this.D, 0);
        u0.c.f17391w.a(this.D, 0);
        u0.c.f17389u.a(this.D, 0);
        w0.e.f17810a.a(this.D, 0);
        w0.e.f17813d.a(this.D, 0);
        w0.e.f17814e.a(this.D, 0);
        o1.v vVar = e.c.H;
        vVar.b();
        vVar.a(e.a.f(), -500);
    }
}
