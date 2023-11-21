# 线程数（并发数），整数>0
ThreadGroup.num_threads=${__P(numThreads,1)}

# 设置启动时间，单位：秒
ThreadGroup.ramp_time=${__P(rampTime,1)}

# 循环次数，按次执行时生效，循环次数，整数>0
LoopController.loops=${__P(loops,1)}

# 循环次数是否永远循环执行，按照时间运行设置true，按照次数运行设置false
LoopController.continue_forever=false

# 调度器，按照时间运行设置true，按照次数运行设置false
ThreadGroup.scheduler=false

# 持续时间，按时间运行时生效，单位：秒
ThreadGroup.duration=${__P(duration,1)}

# 启动延迟时间，按时间运行时生效，单位：秒
ThreadGroup.delay=${__P(delay,1)}
