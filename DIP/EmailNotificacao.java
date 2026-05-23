package DIP;

public class EmailNotificacao implements CanalNotificacao {
    public void enviar(String mensagem) {
        System.out.println("Email enviado: " + mensagem);
    }
}
