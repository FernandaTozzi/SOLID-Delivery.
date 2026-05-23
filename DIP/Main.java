package DIP;

public class Main {
    public static void main(String[] args) {
        CanalNotificacao email = new EmailNotificacao();
        CanalNotificacao sms = new SMSNotificacao();
        CanalNotificacao whatsapp = new WhatsAppNotificacao();

        SistemaNotificacao sistemaEmail = new SistemaNotificacao(email);
        SistemaNotificacao sistemaSMS = new SistemaNotificacao(sms);
        SistemaNotificacao sistemaWhatsApp = new SistemaNotificacao(whatsapp);

        sistemaEmail.notificarPedidoCriado();
        sistemaSMS.notificarPedidoCriado();
        sistemaWhatsApp.notificarPedidoCriado();
    }
}
