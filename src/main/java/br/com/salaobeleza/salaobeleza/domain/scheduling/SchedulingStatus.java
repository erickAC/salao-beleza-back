package br.com.salaobeleza.salaobeleza.domain.scheduling;

public enum SchedulingStatus {
  SCHEDULED(true, true),
  CANCELLED(false, true),
  DONE(false, false);

  private final boolean cancellable;
  private final boolean delete;

  SchedulingStatus(boolean cancellable, boolean delete) {
    this.cancellable = cancellable;
    this.delete = delete;
  }

  public boolean isCancellable() {
    return cancellable;
  }

  public boolean isDelete() {
    return delete;
  }
}
