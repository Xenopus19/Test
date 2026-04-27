//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ProxyInternet internet = new ProxyInternet();
    OfficeWorker officeWorker = new OfficeWorker(internet);
    officeWorker.connect();
}
