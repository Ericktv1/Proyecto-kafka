package co.vinni.kafka.SBConsumidor.web;

import co.vinni.kafka.SBConsumidor.model.Invoice;
import co.vinni.kafka.SBConsumidor.service.InvoiceService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import java.time.format.DateTimeFormatter;
import java.time.ZoneId;


import java.util.Collection;

@RestController
@RequestMapping("/invoices")
@CrossOrigin
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @GetMapping
    public Collection<Invoice> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Invoice one(@PathVariable String id) {
        return service.findById(id).orElseThrow(() -> new RuntimeException("Invoice not found"));
    }
    @GetMapping("/by-order/{orderId}")
    public Invoice byOrder(@PathVariable String orderId) {
        return service.findAll().stream()
                .filter(i -> orderId.equals(i.getOrderId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invoice not found"));
    }


    @GetMapping(value = "/{id}/html", produces = MediaType.TEXT_HTML_VALUE)
    public String printable(@PathVariable String id) {
        var inv = service.findById(id).orElseThrow(() -> new RuntimeException("Invoice not found"));

        var nf = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("es", "CO"));
        nf.setMaximumFractionDigits(0);

        String items    = String.join(", ", inv.getItems() == null ? java.util.List.of() : inv.getItems());
        String subtotal = nf.format(inv.getSubtotal());
        String iva      = nf.format(inv.getTax());
        String total    = nf.format(inv.getTotal());

        String html = """
<!doctype html>
<html lang="es">
<head>
<meta charset="utf-8">
<title>Factura</title>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
  :root{
    --bg:#0b1020; --panel:#ffffff; --ink:#0f172a; --muted:#6b7280;
    --brand:#11183a; --accent:#6aa4ff; --border:#e5e7eb; --radius:14px;
  }
  *{box-sizing:border-box}
  html,body{background:#f6f7fb; margin:0; font-family:ui-sans-serif,system-ui,Segoe UI,Roboto,Helvetica,Arial}
  .shell{max-width:880px; margin:28px auto; padding:0 16px}
  .card{
    background:var(--panel); border:1px solid var(--border); border-radius:var(--radius);
    box-shadow:0 10px 30px rgba(2,6,23,.07);
  }
  .head{
    display:flex; justify-content:space-between; align-items:flex-start; gap:18px; padding:22px 24px 8px 24px;
  }
  .brand{display:flex; gap:12px; align-items:center;}
  .logo{width:42px; height:42px; border-radius:9px; background:linear-gradient(180deg,#16245d,#0d1745);}
  h1{margin:0; font-size:22px; color:var(--ink)}
  .meta{display:grid; gap:6px; color:var(--muted); font-size:14px; text-align:right;}
  .row{display:grid; grid-template-columns:1fr 1fr; gap:16px; padding:0 24px 16px 24px}
  .k{color:var(--muted); font-size:13px}
  .v{color:var(--ink); font-weight:700}
  .section{padding:0 24px 18px 24px}
  .section h3{margin:0 0 8px 0; color:var(--ink); font-size:16px}
  .items{
    width:100%; border-collapse:collapse; overflow:hidden; border-radius:10px; border:1px solid var(--border);
  }
  .items td,.items th{padding:10px 12px; border-bottom:1px solid var(--border)}
  .items th{background:#f8fafc; text-align:left; font-weight:800; color:#334155}
  .sum{width:100%; border-collapse:collapse; margin-top:10px}
  .sum td{padding:10px 12px; border-top:1px solid var(--border)}
  .right{text-align:right}
  .total{font-weight:800; color:#0f172a}
  .footer{
    padding:12px 24px 22px 24px; color:var(--muted); font-size:12px;
    display:flex; justify-content:space-between; align-items:center; gap:12px
  }
  .btn-print{
    appearance:none; border:none; cursor:pointer; padding:10px 14px; border-radius:10px;
    background:linear-gradient(180deg,#6aa4ff,#4d7fff); color:#06122b; font-weight:800;
    box-shadow:0 6px 16px rgba(87,139,255,.35);
  }
  @media print{
    html,body{background:#fff}
    .shell{margin:0; padding:0}
    .card{box-shadow:none; border:none}
    .btn-print{display:none}
  }
</style>
</head>
<body>
  <div class="shell">
    <div class="card">
      <div class="head">
        <div class="brand">
          <div class="logo"></div>
          <div>
            <h1>Factura</h1>
            <div class="k">Restaurante</div>
          </div>
        </div>
        <div class="meta">
          <div><span class="k">Pedido:</span> <span class="v">{{ORDER_ID}}</span></div>
          <div><span class="k">Cliente:</span> <span class="v">{{CLIENT}}</span></div>
          <div><span class="k">Fecha:</span> <span class="v">{{DATE}}</span></div>
        </div>
      </div>

      <div class="section">
        <h3>Ítems</h3>
        <table class="items">
          <thead><tr><th>Descripción</th></tr></thead>
          <tbody>
            <tr><td>{{ITEMS}}</td></tr>
          </tbody>
        </table>

        <table class="sum">
          <tbody>
            <tr><td class="right k">Subtotal</td><td class="right">{{SUBTOTAL}}</td></tr>
            <tr><td class="right k">IVA (19%)</td><td class="right">{{IVA}}</td></tr>
            <tr><td class="right total">Total</td><td class="right total">{{TOTAL}}</td></tr>
          </tbody>
        </table>
      </div>

      <div class="footer">
        <button class="btn-print" onclick="window.print()">Imprimir / Guardar PDF</button>
        <div>Gracias por tu compra 🤍</div>
      </div>
    </div>
  </div>
</body>
</html>
""";
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
                .withZone(ZoneId.systemDefault());

        String fechaBonita = fmt.format(inv.getCreatedAt());


        // Reemplazos seguros (no chocan con % del CSS)
        html = html.replace("{{ORDER_ID}}", inv.getOrderId())
                .replace("{{CLIENT}}", inv.getCustomerName() == null ? "" : inv.getCustomerName())
                .replace("{{DATE}}", fechaBonita)
                .replace("{{ITEMS}}", items)
                .replace("{{SUBTOTAL}}", subtotal)
                .replace("{{IVA}}", iva)
                .replace("{{TOTAL}}", total);

        return html;
    }


}
