<template>
  <div class="my-courses">
    <h2>我的课程</h2>
    <el-row :gutter="20" v-loading="loading">
      <el-col :span="6" v-for="course in courses" :key="course.id">
        <el-card class="course-card" @click="$router.push(`/learn/${course.id}`)">
          <img :src="course.coverImage || '/default-course.jpg'" class="course-cover" />
          <div class="course-info">
            <h3>{{ course.title }}</h3>
            <el-progress :percentage="50" />
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getMyCourses } from '@/api/enrollment'

const loading = ref(false)
const courses = ref([])

const loadMyCourses = async () => {
  loading.value = true
  try {
    courses.value = await getMyCourses()
  } catch (error) {
    console.error('加载我的课程失败:', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadMyCourses()
})
</script>

<style scoped>
.my-courses {
  max-width: 1200px;
  margin: 0 auto;
}

.course-card {
  cursor: pointer;
  margin-bottom: 20px;
}

.course-cover {
  width: 100%;
  height: 160px;
  object-fit: cover;
}

.course-info {
  padding: 12px 0;
}
</style>
