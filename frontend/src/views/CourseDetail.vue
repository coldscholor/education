<template>
  <div class="course-detail">
    <el-card v-loading="loading">
      <!-- 课程详情页面 - 待完善 -->
      <h2>{{ course.title }}</h2>
      <p>{{ course.description }}</p>
      
      <el-button v-if="!course.isEnrolled" type="primary" @click="handleEnroll">
        选修课程
      </el-button>
      <el-button v-else @click="$router.push(`/learn/${course.id}`)">
        开始学习
      </el-button>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getCourseDetail } from '@/api/course'
import { enrollCourse } from '@/api/enrollment'
import { ElMessage } from 'element-plus'

const route = useRoute()
const loading = ref(false)
const course = ref({})

const loadCourseDetail = async () => {
  loading.value = true
  try {
    course.value = await getCourseDetail(route.params.id)
  } catch (error) {
    console.error('加载课程详情失败:', error)
  } finally {
    loading.value = false
  }
}

const handleEnroll = async () => {
  try {
    await enrollCourse(route.params.id)
    ElMessage.success('选课成功')
    loadCourseDetail()
  } catch (error) {
    console.error('选课失败:', error)
  }
}

onMounted(() => {
  loadCourseDetail()
})
</script>
