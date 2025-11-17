<template>
  <div class="course-list">
    <div class="search-bar">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索课程"
        clearable
        @keyup.enter="handleSearch"
      >
        <template #append>
          <el-button :icon="Search" @click="handleSearch" />
        </template>
      </el-input>
      
      <el-select v-model="selectedCategory" placeholder="选择分类" clearable @change="handleSearch">
        <el-option label="全部" value="" />
        <el-option label="编程" value="编程" />
        <el-option label="设计" value="设计" />
        <el-option label="语言" value="语言" />
      </el-select>
    </div>

    <el-row :gutter="20" v-loading="loading">
      <el-col :span="6" v-for="course in courses" :key="course.id">
        <el-card class="course-card" shadow="hover" @click="$router.push(`/courses/${course.id}`)">
          <img :src="course.coverImage || '/default-course.jpg'" class="course-cover" />
          <div class="course-info">
            <h3>{{ course.title }}</h3>
            <p class="course-desc">{{ course.description }}</p>
            <div class="course-meta">
              <span><el-icon><User /></el-icon> {{ course.teacherName }}</span>
              <span><el-icon><UserFilled /></el-icon> {{ course.enrollmentCount }}</span>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :total="total"
      layout="total, prev, pager, next"
      @current-change="loadCourses"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getCourseList } from '@/api/course'
import { Search } from '@element-plus/icons-vue'

const loading = ref(false)
const courses = ref([])
const currentPage = ref(1)
const pageSize = ref(12)
const total = ref(0)
const searchKeyword = ref('')
const selectedCategory = ref('')

const loadCourses = async () => {
  loading.value = true
  try {
    const data = await getCourseList({
      pageNum: currentPage.value,
      pageSize: pageSize.value,
      keyword: searchKeyword.value,
      category: selectedCategory.value
    })
    courses.value = data.records || []
    total.value = data.total || 0
  } catch (error) {
    console.error('加载课程失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  currentPage.value = 1
  loadCourses()
}

onMounted(() => {
  loadCourses()
})
</script>

<style scoped>
.course-list {
  max-width: 1200px;
  margin: 0 auto;
}

.search-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 24px;
}

.search-bar .el-input {
  flex: 1;
}

.course-card {
  cursor: pointer;
  margin-bottom: 20px;
  transition: transform 0.3s;
}

.course-card:hover {
  transform: translateY(-5px);
}

.course-cover {
  width: 100%;
  height: 160px;
  object-fit: cover;
}

.course-info {
  padding: 12px 0;
}

.course-info h3 {
  font-size: 16px;
  margin-bottom: 8px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.course-desc {
  font-size: 14px;
  color: #909399;
  margin-bottom: 12px;
  height: 40px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.course-meta {
  display: flex;
  justify-content: space-between;
  font-size: 12px;
  color: #909399;
}

.course-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.el-pagination {
  margin-top: 24px;
  justify-content: center;
}
</style>
