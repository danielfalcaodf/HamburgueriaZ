package com.example.hamburgueriaz;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final double PRECO_BASE      = 20.0;
    private static final double PRECO_BACON     = 2.0;
    private static final double PRECO_QUEIJO    = 2.0;
    private static final double PRECO_ONION     = 3.0;

    private int quantidade = 1;

    private EditText edtNomeCliente;
    private CheckBox chkBacon;
    private CheckBox chkQueijo;
    private CheckBox chkOnionRings;
    private TextView txtQuantidadeValor;
    private TextView txtTotalPedido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNomeCliente     = findViewById(R.id.edtNomeCliente);
        chkBacon           = findViewById(R.id.chkBacon);
        chkQueijo          = findViewById(R.id.chkQueijo);
        chkOnionRings      = findViewById(R.id.chkOnionRings);
        txtQuantidadeValor = findViewById(R.id.txtQuantidadeValor);
        txtTotalPedido     = findViewById(R.id.txtTotalPedido);

        Button btnAumentar     = findViewById(R.id.btnAumentar);
        Button btnDiminuir     = findViewById(R.id.btnDiminuir);
        Button btnEnviarPedido = findViewById(R.id.btnEnviarPedido);

        // Atualiza total ao marcar/desmarcar adicionais
        CompoundButton.OnCheckedChangeListener atualizarTotal =
                new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                atualizarTotalNaTela();
            }
        };
        chkBacon.setOnCheckedChangeListener(atualizarTotal);
        chkQueijo.setOnCheckedChangeListener(atualizarTotal);
        chkOnionRings.setOnCheckedChangeListener(atualizarTotal);

        btnAumentar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                somar();
            }
        });

        btnDiminuir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                subtrair();
            }
        });

        btnEnviarPedido.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mostrarResumo();
            }
        });

        // Exibe o total inicial
        atualizarTotalNaTela();
    }

    private void somar() {
        quantidade++;
        txtQuantidadeValor.setText(String.valueOf(quantidade));
        atualizarTotalNaTela();
    }

    private void subtrair() {
        if (quantidade > 1) {
            quantidade--;
            txtQuantidadeValor.setText(String.valueOf(quantidade));
            atualizarTotalNaTela();
        }
    }

    private double calcularTotal() {
        double adicionais = 0;
        if (chkBacon.isChecked())      adicionais += PRECO_BACON;
        if (chkQueijo.isChecked())     adicionais += PRECO_QUEIJO;
        if (chkOnionRings.isChecked()) adicionais += PRECO_ONION;
        return (PRECO_BASE + adicionais) * quantidade;
    }

    private void atualizarTotalNaTela() {
        double total = calcularTotal();
        txtTotalPedido.setText("Total: R$ " + String.format("%.2f", total));
    }

    private String montarResumo() {
        String nome = edtNomeCliente.getText().toString().trim();
        if (nome.isEmpty()) nome = "(não informado)";
        double total = calcularTotal();
        return "Cliente: " + nome + "\n"
                + "Tem Bacon? "       + (chkBacon.isChecked()      ? "Sim" : "Não") + "\n"
                + "Tem Queijo? "      + (chkQueijo.isChecked()     ? "Sim" : "Não") + "\n"
                + "Tem Onion Rings? " + (chkOnionRings.isChecked() ? "Sim" : "Não") + "\n"
                + "Quantidade: "      + quantidade + "\n"
                + "Preço final: R$ "  + String.format("%.2f", total);
    }

    private void mostrarResumo() {
        final String resumo = montarResumo();
        final String nome = edtNomeCliente.getText().toString().trim().isEmpty()
                ? "(não informado)" : edtNomeCliente.getText().toString().trim();

        new AlertDialog.Builder(this)
                .setTitle("Resumo do pedido")
                .setMessage(resumo)
                .setPositiveButton("Enviar pedido", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Intent intent = new Intent(Intent.ACTION_SENDTO);
                        intent.setData(Uri.parse("mailto:"));
                        intent.putExtra(Intent.EXTRA_SUBJECT, "Pedido de " + nome);
                        intent.putExtra(Intent.EXTRA_TEXT, resumo);
                        startActivity(intent);
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}