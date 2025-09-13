/**
 * @Author: caosinan
 * @Created: 2025/9/13 0:18
 * @Description:多线程执行效率DEMO
 */
public class MultiThreadEfficiencyDemo {
    /**
     * 模拟下载任务
     * @param taskId
     */
    public static void download(int taskId) {
        try{
            System.out.println("任务" + taskId + "开始下载..." + Thread.currentThread().getName());
            Thread.sleep(1000);
            System.out.println("任务" + taskId + "下载完成..."+ Thread.currentThread().getName());
        } catch (InterruptedException e) {
           e.printStackTrace();
        }
    }
    /**
     * 单线程下载任务
     */
    public static void singleThread(){
        long start = System.currentTimeMillis();
        for (int i = 1; i <= 5; i++) {
            download(i);
        }
        long end = System.currentTimeMillis();
        System.out.println("单线程耗时：" + (end - start) + "ms");
    }

    public static void multiThread(){
        long start = System.currentTimeMillis();
        Thread[] threads = new Thread[5];
        for(int i = 1; i <= 5; i++){
            final int taskId = i;
            threads[i-1] = new Thread(() -> download(taskId));
            threads[i-1].start();
        }
        for(Thread thread : threads){
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("多线程耗时：" + (end - start) + "ms");
    }

    public static void main(String [] args) throws InterruptedException{
        singleThread();
        multiThread();
    }

}
