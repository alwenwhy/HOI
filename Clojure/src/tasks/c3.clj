(ns tasks.c3)

(defn parallel-filter
  ([predicate collection] (parallel-filter predicate collection 100 4))
  ([predicate collection elems-size task-count]
   (lazy-seq (->> collection
                  (partition-all elems-size)
                  (partition-all task-count)
                  (mapcat (fn [elems]
                            (let [tasks (mapv #(future (doall (filter predicate %)))
                                              elems)]
                              (mapcat deref tasks))))))))


(defn benchmark
  []
  (let [collection (range 1000)
        predicate #(do (Thread/sleep 5) (even? %))]
    (println "Seq filter:")
    (time (doall (filter predicate collection)))
    (println "Prl filter:")
    (time (doall (parallel-filter predicate collection)))
    nil))

(comment
  In Calva use Ctrl+Enter to launch block below

  (benchmark)
  )