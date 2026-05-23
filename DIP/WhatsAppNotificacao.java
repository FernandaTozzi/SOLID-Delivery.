package DIP;

public class WhatsAppNotificacao implements CanalNotificacao {
    public void enviar(String mensagem) {
        System.out.println("WhatsApp enviado: " + mensagem);
    }
}
