(ns tasks.c3-test
  (:require [clojure.test :refer [deftest is]]
            [tasks.c3 :refer [parallel-filter]]))

(deftest finite-test
  (is (= (filter even? (range 25)) (parallel-filter even? (range 25) 3 2))))

(deftest infinite-test
  (is (= (take 10 (filter even? (range)))
         (take 10 (parallel-filter even? (range))))))

(deftest empty-test (is (empty? (parallel-filter even? []))))

(deftest lazy-test
  (let [calls (atom 0)
        result (parallel-filter #(do (swap! calls inc) (even? %)) (range))]
    (is (zero? @calls))
    (is (= 0 (first result)))))