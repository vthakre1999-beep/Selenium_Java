

Webdriver driver = new chromedriver();
driver.get("https://qa-tester-two.vercel.app/");

int totalcandidate  = Integer.parseInt(driver.findElement(By.class("lucide lucide-users h-6 w-6 text-slate-800")));
int applied  = Integer.parseInt(driver.findElement(By.class("mt-2 text-3xl font-bold text-sky-700")));
int interviewed  = Integer.parseInt(driver.findElement(By.class("text-sm font-medium text-slate-500")));
int hired  = Integer.parseInt(driver.findElement(By.class("flex items-center justify-between")));

System.out.println("Total candidate" + totalcandidate);
System.out.println("Total applied" + applied);
System.out.println("Total interviewed" + interviewed);
System.out.println("Total hired" + hired);



