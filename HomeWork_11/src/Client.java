class Client extends User {

    @Override
    public void register() {
        System.out.println("Client registered");
    }

    @Override
    public void login() {
        System.out.println("Client login");
    }
}