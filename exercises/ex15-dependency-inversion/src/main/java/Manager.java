/**
 * Exercise (Chapter 9: Design Principles) — the Dependency Inversion Principle.
 *
 * <p>{@code Manager} contains the high-level logic and delegates the work to
 * the supplied {@link IWorker} implementation. {@link Worker} and
 * {@link SuperWorker} both implement that interface.
 *
 * <p>Relevant reading: 9.2.5. DIP (see the "Example: managers and workers"
 * section, which this exercise is based on).
 */
public class Manager {

  private IWorker worker;

  /**
   * Sets the worker that this manager manages.
   *
   * @param worker the worker to manage
   */
  public void setWorker(IWorker worker) {
    this.worker = worker;
  }

  /**
   * Manages the current worker by telling them to do their work.
   *
   * @return a description of the work that was done
   */
  public String manage() {
    return worker.work();
  }
}
